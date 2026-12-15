const storage = {
    set(key, value) {
        localStorage.setItem(key, JSON.stringify(value));
    },
    get(key) {
        return localStorage.getItem(key)?localStorage.getItem(key).replace('"','').replace('"',''):"";
    },
    getObj(key) {
        return localStorage.getItem(key)?JSON.parse(localStorage.getItem(key)):null;
    },
    remove(key) {
        localStorage.removeItem(key);
    },
    clear() {
	localStorage.clear();
    }
}
export default storage;
// 用于操作浏览器的localStorage。它包含五个方法：set、get、getObj、remove和clear。

// set方法接收两个参数：key和value。它将value转换为JSON字符串并将其存储在localStorage中，键名为key。
// get方法接收一个参数：key。它从localStorage中获取键名为key的值，并返回该值（如果存在）。如果不存在，则返回空字符串。
// getObj方法接收一个参数：key。它从localStorage中获取键名为key的值，并将其解析为JSON对象。如果不存在，则返回null。
// remove方法接收一个参数：key。它从localStorage中删除键名为key的项。
// clear方法不接受任何参数。它清除localStorage中的所有项。