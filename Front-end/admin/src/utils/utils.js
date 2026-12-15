import storage from './storage';
import menu from './menu';
/**
 * 是否有权限
 * @param {*} key
 */
export function isAuth(tableName,key) {
    let role = storage.get("role");
    if(!role){
        role = '管理员';
    }
    let menus = menu.list();
    for(let i=0;i<menus.length;i++){
        if(menus[i].roleName==role){
            for(let j=0;j<menus[i].backMenu.length;j++){
                for(let k=0;k<menus[i].backMenu[j].child.length;k++){
                    if(tableName==menus[i].backMenu[j].child[k].tableName){
                        let buttons = menus[i].backMenu[j].child[k].buttons.join(',');
                        return buttons.indexOf(key) !== -1 || false
                    }
                }
            }
        }
    }
    // for(let i=0;i<menus.length;i++){
    //     if(menus[i].roleName==role){
    //         for(let j=0;j<menus[i].backMenu.length;j++){
    //             if(menus[i].backMenu[j].tableName==tableName){
    //                 let buttons = menus[i].backMenu[j].child[0].buttons.join(',');
    //                 return buttons.indexOf(key) !== -1 || false
    //             }
    //         }
    //     }
    // }
    return false;
}
//用于检查用户是否具有访问特定表格和按钮的权限。它首先从存储中获取用户的角色，如果没有角色，则默认为管理员。然后，它遍历菜单列表，
// 查找与用户角色匹配的菜单项。接下来，它遍历该菜单项的子菜单，查找与给定表格名称匹配的子菜单项。
// 最后，它检查子菜单项中的按钮数组是否包含给定的键（即按钮名称），如果包含，则返回true，表示用户具有访问权限；否则返回false。




/**
 *  * 获取当前时间（yyyy-MM-dd hh:mm:ss）
 *   */
// 用于获取当前日期和时间。函数名为getCurDateTime，它不需要任何参数。函数内部首先创建一个Date对象，然后分别获取年、
// 月、日、时、分、秒的值。对于月份和日期，如果它们的值小于10，就在它们前面加上一个'0'，以确保它们始终是两位数。最后，
// 将这些值拼接成一个字符串并返回。
export function getCurDateTime() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate(),
    hour = currentTime.getHours(),
    minute = currentTime.getMinutes(),
    second = currentTime.getSeconds();
    return year + "-" + month + "-" + day + " " +hour +":" +minute+":"+second;
}

/**
 *  * 获取当前日期（yyyy-MM-dd）
 *   */
// 用于获取当前日期。函数名为getCurDate，它不需要任何参数。函数内部首先创建一个Date对象，
// 然后分别获取年、月、日的值。对于月份和日期，如果它们的值小于10，就在它们前面加上一个'0'，
// 以确保它们始终是两位数。最后，将这些值拼接成一个字符串并返回。
export function getCurDate() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate();
    return year + "-" + month + "-" + day;
}
