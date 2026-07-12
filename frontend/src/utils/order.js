export const statusText = (s) => ({ 0: '待支付', 1: '已支付', 2: '已取消', 3: '已退款' }[s] || '未知')
export const statusType = (s) => ({ 0: 'warning', 1: 'success', 2: 'info', 3: 'danger' }[s] || 'info')
