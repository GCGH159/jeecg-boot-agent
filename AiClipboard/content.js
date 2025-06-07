// content.js
// 监听来自背景脚本的消息
chrome.runtime.onMessage.addListener(function(request, sender, sendResponse) {
    if (request.action === "getPageInfo") {
      sendResponse({
        pageTitle: document.title // 获取当前页面的标题
      });
    }
  });