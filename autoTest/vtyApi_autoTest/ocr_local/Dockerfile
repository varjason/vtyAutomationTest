# Dockerfile
FROM python:3.11-slim AS build

WORKDIR /opt/app
RUN pip install --no-cache-dir flask ddddocr

COPY app.py .

EXPOSE 5000
CMD ["python", "app.py"]
