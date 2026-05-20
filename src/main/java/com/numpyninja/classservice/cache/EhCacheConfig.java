package com.numpyninja.classservice.cache;

import com.numpyninja.classservice.security.UserDetailsImpl;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.ehcache.config.CacheConfiguration;
import org.ehcache.config.builders.CacheEventListenerConfigurationBuilder;
import org.ehcache.config.builders.CacheConfigurationBuilder;
import org.ehcache.config.builders.ExpiryPolicyBuilder;
import org.ehcache.config.builders.ResourcePoolsBuilder;
import org.ehcache.config.units.EntryUnit;
import org.ehcache.event.EventType;
import org.ehcache.jsr107.Eh107Configuration;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetails;

import javax.cache.Cache;
import javax.cache.CacheManager;
import javax.cache.Caching;
import javax.cache.spi.CachingProvider;
import java.time.Duration;
import java.util.List;

@Getter
@Slf4j
@Configuration
//@EnableCaching
@SuppressWarnings("deprecation")
public class EhCacheConfig implements UserCache {
	// Getter methods for accessing the caches
	private Cache<String, List> lmsCache;
	private Cache<String, UserDetailsImpl> userLoginCache;

	@Bean
	public CacheManager getCacheManager() {
		// Cache initialization
		CachingProvider cachingProvider = Caching.getCachingProvider();
		log.info("cachingProvider:" + cachingProvider);
		CacheManager cacheManager = cachingProvider.getCacheManager();
		log.info("cacheManager: " + cacheManager);

		// Initialize LMSCache with event listener
		CacheConfiguration<String, List> lmsCacheConfig = CacheConfigurationBuilder
				.newCacheConfigurationBuilder(String.class, List.class,
						ResourcePoolsBuilder.newResourcePoolsBuilder().heap(15, EntryUnit.ENTRIES))
				.add(CacheEventListenerConfigurationBuilder
						.newEventListenerConfiguration(new CustomCacheEventListener(), EventType.CREATED,
								EventType.UPDATED, EventType.EXPIRED, EventType.REMOVED)
						.unordered().asynchronous())
				.withExpiry(ExpiryPolicyBuilder.noExpiration()).build();
		javax.cache.configuration.Configuration<String, List> lmsEhCacheConfig = Eh107Configuration
				.fromEhcacheCacheConfiguration(lmsCacheConfig);
		this.lmsCache = cacheManager.createCache("LMSCache", lmsEhCacheConfig);

		// Initialize UserLoginCache
		javax.cache.configuration.Configuration<String, UserDetailsImpl> userLoginCacheConfig = Eh107Configuration
				.fromEhcacheCacheConfiguration(CacheConfigurationBuilder
						.newCacheConfigurationBuilder(String.class, UserDetailsImpl.class,
								ResourcePoolsBuilder.newResourcePoolsBuilder().heap(250, EntryUnit.ENTRIES))
						.add(CacheEventListenerConfigurationBuilder
								.newEventListenerConfiguration(new CustomCacheEventListener(), EventType.CREATED,
										EventType.UPDATED, EventType.EXPIRED, EventType.REMOVED)
								.asynchronous().unordered())
						.withExpiry(ExpiryPolicyBuilder.timeToIdleExpiration(Duration.ofHours(8))).build());
		this.userLoginCache = cacheManager.createCache("UserLoginCache", userLoginCacheConfig);
		return cacheManager;

	}

	@Bean
	public CustomCacheEventListener customCacheEventListener() {
		return new CustomCacheEventListener();
	}

	/**
	 * Obtains a {@link UserDetails} from the cache.
	 *
	 * @param username used to place the user in the cache
	 * @return the populated <code>UserDetails</code> or <code>null</code> if the
	 *         user could not be found or if the cache entry has expired
	 */
	@Override
	public UserDetails getUserFromCache(String username) {
//        log.info("Retrieving user '{}' from cache...", username);
		if (userLoginCache != null) {
			UserDetails userDetails = userLoginCache.get(username);
			if (userDetails != null) {
				log.info("User '{}' retrieved from cache successfully.", username);
			} else {
				log.info("User '{}' not found in cache.", username);
			}
			return userDetails;
		} else {
			log.warn("User cache is not initialized.");
			return null;
		}
	}

	/**
	 * Places a {@link UserDetails} in the cache. The <code>username</code> is the
	 * key used to subsequently retrieve the <code>UserDetails</code>.
	 *
	 * @param user the fully populated <code>UserDetails</code> to place in the
	 *             cache
	 */
	@Override
	public void putUserInCache(UserDetails user) {
		log.info("Putting user '{}' in cache...", user.getUsername());
		userLoginCache.put(user.getUsername(), (UserDetailsImpl) user);
		log.info("User '{}' put in cache successfully.", user.getUsername());

	}

	/**
	 * Removes the specified user from the cache. The <code>username</code> is the
	 * key used to remove the user. If the user is not found, the method should
	 * simply return (not thrown an exception).
	 * <p>
	 * Some cache implementations may not support eviction from the cache, in which
	 * case they should provide appropriate behaviour to alter the user in either
	 * its documentation, via an exception, or through a log message.
	 *
	 * @param username to be evicted from the cache
	 */
	@Override
	public void removeUserFromCache(String username) {
		log.info("Removing user '{}' from cache...", username);
		userLoginCache.remove(username);
		log.info("User '{}' removed from cache successfully.", username);

	}
}
