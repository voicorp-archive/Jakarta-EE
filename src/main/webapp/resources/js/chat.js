function receiveChatMessage(message) {
    const item = document.createElement('li');
    item.textContent = message.from + (message.to ? ' → ' + message.to : '') + ': ' + message.content;
    document.getElementById('chatMessages').append(item);
}
