package com.hunkyhsu.springdemo;

import org.junit.Test;

public class HttpClientTests {
    /**
     * 测试 HttpGet方法
     * @throws Exception
     */
    @Test
    public void testGet() throws Exception{
//        // 创建Http Client对象
//        CloseableHttpClient httpClient = HttpClients.createDefault();
//        // 创建Http的请求对象（Get or Post）
//        HttpGet httpGet = new HttpGet("http://localhost:8080/admin/shop/status");
//        // 调用Http Client的execute方法发送请求
//        CloseableHttpResponse response = httpClient.execute(httpGet);
//        // 解析服务器返回内容
//        int statusCode = response.getStatusLine().getStatusCode();
//        System.out.println(statusCode);
//        HttpEntity entity = response.getEntity();
//        String content = EntityUtils.toString(entity);
//        System.out.println(content);
//
//        // 关闭资源
//        response.close();
//        httpClient.close();
    }
    /**
     * 测试 HttpPost方法
     * @throws Exception
     */
    @Test
    public void testPost() throws Exception{
//        // 创建Http Client对象
//        CloseableHttpClient httpClient = HttpClients.createDefault();
//        // 创建Http的请求对象（Get or Post）
//        HttpPost httpPost = new HttpPost("http://localhost:8080/admin/employee/login");
//        JSONObject  jsonObject = new JSONObject();
//        jsonObject.put("username","admin");
//        jsonObject.put("password","123456");
//        StringEntity stringEntity = new StringEntity(jsonObject.toString());
//        stringEntity.setContentEncoding("UTF-8");
//        stringEntity.setContentType("application/json");
//        httpPost.setEntity(stringEntity);
//        // 调用Http Client的execute方法发送请求
//        CloseableHttpResponse response = httpClient.execute(httpPost);
//        // 解析服务器返回内容
//        int statusCode = response.getStatusLine().getStatusCode();
//        System.out.println(statusCode);
//        HttpEntity entity = response.getEntity();
//        String content = EntityUtils.toString(entity);
//        System.out.println(content);
//
//        // 关闭资源
//        response.close();
//        httpClient.close();
    }
}
