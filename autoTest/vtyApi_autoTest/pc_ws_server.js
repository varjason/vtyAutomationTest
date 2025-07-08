// server.js
const express = require('express');
const WebSocket = require('ws');

const app = express();
const port = 3000;

// 用于测试的 access_token，建议从环境变量读取
const ACCESS_TOKEN = 'YOUR_ACCESS_TOKEN_HERE';

app.get('/ws-test', async (req, res) => {
  const results = {
    success: false,
    response: null,
    error: null
  };

  const ws = new WebSocket(
    'wss://api.livechatinc.com/v3.5/customer/rtm/ws?organization_id=de43be02-5458-4fc6-93c0-8a8010cc9ddf&x-region=us-south1',
    {
      headers: {
        Authorization: `Bearer ${ACCESS_TOKEN}`
      }
    }
  );

  ws.on('open', () => {
    console.log('[✔] WebSocket connected.');

    // 向服务端发送初始化消息，根据需要修改
    ws.send(JSON.stringify({
      action: 'login',
      payload: {
        version: '3.5'
      }
    }));
  });

  ws.on('message', (data) => {
    console.log('[←] Message received:', data);
    results.success = true;
    results.response = JSON.parse(data);
    ws.close();
    return res.json(results);
  });

  ws.on('error', (err) => {
    console.error('[✘] WebSocket error:', err.message);
    results.error = err.message;
    return res.status(500).json(results);
  });

  ws.on('close', () => {
    console.log('[i] WebSocket connection closed.');
  });

  // 防止无响应情况
  setTimeout(() => {
    if (!results.success) {
      results.error = 'Timeout: No response from WebSocket';
      res.status(504).json(results);
    }
  }, 5000);
});

app.listen(port, () => {
  console.log(`Local WebSocket bridge server running at http://localhost:${port}`);
});