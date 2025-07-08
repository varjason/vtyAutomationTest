// server.js
const express = require('express');
const WebSocket = require('ws');
const app = express();
const port = 3000;

app.use(express.json()); // 支持 POST json

// 通用函数：执行 WebSocket 测试
function runWebSocketTest({ url, headers = {}, initMessage = null, timeout = 5000 }) {
  return new Promise((resolve, reject) => {
    const ws = new WebSocket(url, { headers });
    const result = { success: false, response: null, error: null };

    ws.on('open', () => {
      console.log('[WS OPEN]', url);
      if (initMessage) {
        ws.send(JSON.stringify(initMessage));
      }
    });

    ws.on('message', (data) => {
      console.log('[WS MSG]', data.toString());
      result.success = true;
      result.response = data.toString();
      ws.close();
      resolve(result);
    });

    ws.on('error', (err) => {
      result.error = err.message;
      reject(result);
    });

    setTimeout(() => {
      if (!result.success) {
        result.error = 'Timeout waiting for response';
        ws.terminate();
        reject(result);
      }
    }, timeout);
  });
}

// case 1：LiveChat WebSocket 接口-login
app.get('/ws-test/chatLogin', async (req, res) => {
  const token = req.query.token || 'YOUR_ACCESS_TOKEN';
  try {
    const result = await runWebSocketTest({
      url: 'wss://api.livechatinc.com/v3.5/customer/rtm/ws?organization_id=de43be02-5458-4fc6-93c0-8a8010cc9ddf&x-region=us-south1',
      headers: { Authorization: `Bearer ${token}` },
      initMessage: { action: 'login', payload: { version: '3.5' } }
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});

// case 2：LiveChat WebSocket 接口-accept_greeting
app.get('/ws-test/chatAccept_Greeting', async (req, res) => {
  const token = req.query.token || 'YOUR_ACCESS_TOKEN';
  try {
    const result = await runWebSocketTest({
      url: 'wss://api.livechatinc.com/v3.5/customer/rtm/ws?organization_id=de43be02-5458-4fc6-93c0-8a8010cc9ddf&x-region=us-south1',
      headers: { Authorization: `Bearer ${token}` },
      initMessage: { action: 'accept_greeting', payload: { version: '3.5' } }
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});


// case 3：LiveChat WebSocket 接口-incoming_greeting
app.get('/ws-test/chatIncoming_Greeting', async (req, res) => {
  const token = req.query.token || 'YOUR_ACCESS_TOKEN';
  try {
    const result = await runWebSocketTest({
      url: 'wss://api.livechatinc.com/v3.5/customer/rtm/ws?organization_id=de43be02-5458-4fc6-93c0-8a8010cc9ddf&x-region=us-south1',
      headers: { Authorization: `Bearer ${token}` },
      initMessage: { action: 'incoming_greeting', payload: { version: '3.5' } }
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});

// case 4：LiveChat WebSocket 接口-greeting_accepted
app.get('/ws-test/chatGreeting_Accepted', async (req, res) => {
  const token = req.query.token || 'YOUR_ACCESS_TOKEN';
  try {
    const result = await runWebSocketTest({
      url: 'wss://api.livechatinc.com/v3.5/customer/rtm/ws?organization_id=de43be02-5458-4fc6-93c0-8a8010cc9ddf&x-region=us-south1',
      headers: { Authorization: `Bearer ${token}` },
      initMessage: { action: 'greeting_accepted', payload: { version: '3.5' } }
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});

// case 5：Echo WebSocket（测试用）-wsssgp.im.qcloud.com
app.get('/ws-test/wsim', async (req, res) => {
  const token = req.query.token || 'YOUR_ACCESS_TOKEN';
  try {
    const result = await runWebSocketTest({
      url: 'wss://wsssgp.im.qcloud.com/binfo?sdkappid=20015196&instanceid=9862653e75b4e598f119f4ac79d52707&random=0.5763785889442374&platform=7&host=windows&version=-1&sdkversion=3.2.0', // 公共回音 WebSocket
      headers: { Authorization: `Bearer ${token}` },
      initMessage: { action: 'Hello World', payload: { version: '3.5' } }
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});

// case 6：Echo WebSocket（测试用）
app.get('/ws-test/echo', async (req, res) => {
  try {
    const result = await runWebSocketTest({
      url: 'wss://pctestcn.cty6668.com/wss', // 公共回音 WebSocket
      initMessage: 'hello world'
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});


// case 7：通用接口：传入 URL、token、消息内容
app.post('/ws-test/custom', async (req, res) => {
  const { url, token, message } = req.body;
  if (!url) return res.status(400).json({ error: 'Missing url' });

  try {
    const result = await runWebSocketTest({
      url,
      headers: token ? { Authorization: `Bearer ${token}` } : {},
      initMessage: message
    });
    res.json(result);
  } catch (err) {
    res.status(500).json(err);
  }
});

app.listen(port, () => {
  console.log(`WebSocket test bridge running at http://localhost:${port}`);
});
