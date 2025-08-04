# -*- coding: utf-8 -*-
# app.py
import os, base64, re
from flask import Flask, request, jsonify
import ddddocr

app = Flask(__name__)
ocr = ddddocr.DdddOcr()  # 一次初始化效率较高 :contentReference[oaicite:5]{index=5}

@app.route("/ocr", methods=["POST"])
def api_ocr():
    img = None

    # 支持 JSON 里传 base64 字符串／Data URL
    if request.is_json:
        raw = request.get_json().get("base64", "")
        if raw.startswith("data:"):
            raw = raw.split(",", 1)[1]
        if isinstance(raw, str):
            try:
                img = base64.b64decode(raw)
            except Exception:
                pass

    # 支持表单文件上传（form-data → field 'image'）
    if img is None and 'image' in request.files:
        img = request.files['image'].read()

    if not img:
        return jsonify({"error": "no base64 or image file uploaded"}), 400

    text = ocr.classification(img)
    return jsonify({"text": text})

if __name__ == "__main__":
    # 必须绑定 0.0.0.0，否则 Docker 内部无法通过 localhost 访问 :contentReference[oaicite:6]{index=6}
    app.run(host="0.0.0.0", port=int(os.environ.get("OCR_PORT", 5000)))
