package com.hunkyhsu.springdemo;

import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class RedisConnectTests {
//    @Autowired
//    private RedisTemplate redisTemplate;
//
//    @Test
//    public void testRedisTemplate() {
//        System.out.println(redisTemplate);
//        // 分别用于操作五种不同value数据类型的Java对象
//        ValueOperations valueOperations = redisTemplate.opsForValue();
//        HashOperations hashOperations = redisTemplate.opsForHash();
//        ListOperations listOperations = redisTemplate.opsForList();
//        SetOperations setOperations = redisTemplate.opsForSet();
//        ZSetOperations zSetOperations = redisTemplate.opsForZSet();
//    }
//
//    @Test
//    public void testStringRedisTemplate() {
//        ValueOperations valueOperations = redisTemplate.opsForValue();
//        // SET key value
//        valueOperations.set("key1", "value1");
//        valueOperations.set("key2", "value2");
//        // GET key
//        String key1 = (String) valueOperations.get("key1");
//        System.out.println(key1);
//        // SETEX key seconds value
//        valueOperations.set("key3", "value3", 30, TimeUnit.SECONDS);
//        // SETNE key value
//        valueOperations.setIfAbsent("key3", "value3");
//        valueOperations.setIfAbsent("key3", "value4");
//
//    }
//
//    @Test
//    public void testHashRedisTemplate() {
//        HashOperations hashOperations = redisTemplate.opsForHash();
//        // HSET key field value
//        hashOperations.put("100", "field1", "value1");
//        hashOperations.put("100", "field2", "value2");
//        hashOperations.put("100", "field3", "value3");
//        // HGET key field
//        String key1 = (String) hashOperations.get("100", "field1");
//        System.out.println(key1);
//        // HDEL key field
//        hashOperations.delete("100", "field3");
//        // HKEYS key
//        Set keys = hashOperations.keys("100");
//        System.out.println(keys);
//        // HVALS key
//        List vals = hashOperations.values("100");
//        System.out.println(vals);
//    }
//
//    @Test
//    public void testListRedisTemplate() {
//        ListOperations listOperations = redisTemplate.opsForList();
//        // LPUSH key value1 [value2...]
//        listOperations.leftPush("mylist", "val1");
//        listOperations.leftPushAll("mylist", "val2", "val3", "val4");
//        // LRANGE key start stop
//        List mylist = listOperations.range("mylist", 0, -1);
//        System.out.println(mylist);
//        List mylist1 = listOperations.range("mylist", 0, 2);
//        System.out.println(mylist1);
//        // RPOP key
//        listOperations.rightPop("mylist");
//        // LLEN key
//        Long len = listOperations.size("mylist");
//        System.out.println(len);
//    }
//
//    @Test
//    public void testSetRedisTemplate() {
//        SetOperations setOperations = redisTemplate.opsForSet();
//        // SADD key num1 [num2...]
//        setOperations.add("set1", "a", "b", "c");
//        setOperations.add("set2", "a", "d", "c");
//        // SMEMBERS key
//        Set members = setOperations.members("set1");
//        System.out.println(members);
//        Set members1 = setOperations.members("set2");
//        System.out.println(members1);
//        // SCARD key
//        Long len = setOperations.size("set2");
//        System.out.println(len);
//        // SINTER key1 [key2...]
//        Set interSet = setOperations.intersect("set1", "set2");
//        System.out.println(interSet);
//        // SUNION key1 [key2...]
//        Set unionSet = setOperations.union("set1", "set2");
//        System.out.println(unionSet);
//        // SREM key num1 [num2...]
//        setOperations.remove("set1", "a");
//        System.out.println(setOperations.members("set1"));
//    }
//
//    @Test
//    public void testZSetRedisTemplate() {
//        ZSetOperations zSetOperations = redisTemplate.opsForZSet();
//        // ZADD key score1 num1 [score2 num2...]
//        zSetOperations.add("zset1", "a", 10);
//        zSetOperations.add("zset1", "b", 20);
//        zSetOperations.add("zset1", "c", 30);
//        zSetOperations.add("zset1", "d", 40);
//        // ARANGE key start stop[WITHSCORES]
//        Set zset = zSetOperations.range("zset1", 0, -1);
//        System.out.println(zset);
//        // ZINCRBY key increment member
//        zSetOperations.incrementScore("zset1","c", 100);
//        System.out.println(zSetOperations.range("zset1", 0, -1));
//        // ZREM key member[member2...]
//        zSetOperations.remove("zset1", "c");
//        System.out.println(zSetOperations.range("zset1", 0, -1));
//    }
//
//    @Test
//    public void testCommonRedisTemplate() {
//        Set keys = redisTemplate.keys("*");
//        System.out.println(keys);
//
//        Boolean exists = redisTemplate.hasKey("zset1");
//        System.out.println(exists);
//        Boolean exists1 = redisTemplate.hasKey("zset111");
//        System.out.println(exists1);
//
//        for (Object key : keys) {
//            DataType type = redisTemplate.type(key);
//            System.out.println(type);
//        }
//
//        redisTemplate.delete("zset1");
//    }
}
