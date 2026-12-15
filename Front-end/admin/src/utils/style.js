const style = {
	listStyle() {
		// searchBtnFontColor--查询按钮字体颜色
		//searchBtnBgColor-----查询按钮背景颜色
		// searchBtnBorderColor-查询按钮边框颜色
		//btnAdAllBorderColor--新增删除按钮边框颜色
		//tableHeaderFontColor--表格头字体颜色
		// tableHeaderBgColor---表格头部背景颜色
		//btnAdAllDelFontColor--删除按钮字体颜色
		//btnAdAllDelBgColor----删除按钮背景颜色
		//btnAdAllAddBgColor----新增按钮背景颜色
		//tableContentFontColor-表格内容字体颜色
		//btnAdAllAddFontColor---新增按钮字体颜色
		return {
			"searchBtnFontColor": "", "pagePosition": "2", "inputFontSize": "14px",
			"inputBorderRadius": "4px", "tableBtnDelFontColor": "rgb(50,65,87)", "tableBtnIconPosition":
				"1", "searchBtnHeight": "auto", "tableBgColor": "rgb(50,65,87)", "inputIconColor": "#C0C4CC",
			"searchBtnBorderRadius": "0", "tableStripe": false, "btnAdAllWarnFontColor": "",
			"tableBtnDelBgColor": "red", "searchBtnIcon": "1", "tableSize": "medium",
			"searchBtnBorderStyle": "dashed", "text": {
				"padding": "0", "boxShadow": "0 0 0px rgba(0,0,0,.1)",
				"margin": "15% auto 0", "borderColor": "rgba(0,0,0,.2)", "backgroundColor": "red",
				"color": "rgba(33, 71, 97, 1)", "borderRadius": "130px", "borderWidth": "0", "width": "90%", "lineHeight":
					"200px", "fontSize": "60px", "borderStyle": "solid"
			}, "tableSelection": true, "searchBtnBorderWidth": "4px",
			"tableContentFontSize": "14px", "searchBtnBgColor": "rgb(64,159,255)", "inputTitleSize": "14px",
			"btnAdAllBorderColor": "transparent", 

			"pageJumper": true, "btnAdAllIconPosition": "1",
			"searchBoxPosition": "1", "tableBtnDetailFontColor": "red", "tableBtnHeight":
				"40px", "pagePager": true, "searchBtnBorderColor": "transparent",
			"tableHeaderFontColor": "#000", "inputTitle": "1", "tableBtnBorderRadius":
				"0", "btnAdAllFont": "1", "btnAdAllDelFontColor": "#fff",
			"tableBtnIcon": "1", "btnAdAllHeight": "auto", "btnAdAllWarnBgColor": "rgb(50,65,87)",
			"btnAdAllBorderWidth": "4px", "tableStripeFontColor": "#606266", "tableBtnBorderStyle": "dashed",
			"inputHeight": "40px", "btnAdAllBorderRadius": "0", "btnAdAllDelBgColor": "rgb(243,109,107)",
			"pagePrevNext": true, "btnAdAllAddBgColor": "", "searchBtnFont": "1",
			"tableIndex": true, "btnAdAllIcon": "1", "tableSortable": true, "pageSizes": true, "tableFit": true, "pageBtnBG": true,
			"searchBtnFontSize": "14px", "tableBtnEditBgColor": "red", "box": {
				"padding": "10px 20px",
				"boxShadow": "0 0 6px rgba(0,0,0,0)", "flag": "1", "backgroundImage": "http://codegen.caihongy.cn/20220122/aff349a4bbd94496ad27ed38f161d5ed.png",
				"background": "#fff"
			}, 
			"inputBorderWidth": "1px", "inputFontPosition": "1", "inputFontColor": "#333", "pageEachNum": 10,
			"tableHeaderBgColor": "rgb(248,248,248)", "inputTitleColor": "#333", "btnAdAllBoxPosition": "1",
			"tableBtnDetailBgColor": "rgba(136, 172, 190, 1)", "inputIcon": "1", "searchBtnIconPosition": "1",
			"btnAdAllFontSize": "14px", "inputBorderStyle": " solid", "tableHoverFontColor": "rgba(0, 0, 0, 1)", "inputBgColor": "#fff", "pageStyle": false,
			"pageTotal": true, "btnAdAllAddFontColor": "rgba(255, 255, 255, 1)", "tableBtnFont": "1", "tableContentFontColor": "rgba(0, 0, 0, 1)",
			"inputBorderColor": "#DCDFE6", "tableShowHeader": true, "tableHoverBgColor": "rgba(136, 172, 190, 1)", "tableBtnFontSize": "14px",
			 "tableBtnBorderColor": "rgba(33, 71, 97, 1)", "inputIconPosition": "1", "tableBorder": true, "btnAdAllBorderStyle": "dashed", 
			 "tableBtnBorderWidth": "4px", "tableStripeBgColor": "#F5F7FA", "tableBtnEditFontColor": "rgba(255, 255, 255, 1)", "tableAlign": "center"
		}
	},
	//详情弹出框内容样式
	addStyle() {
		return {
			"btnSaveFontColor": "#fff", "selectFontSize": "16px", "btnCancelBorderColor": "rgba(191, 191, 191, 1)",
			"inputBorderRadius": "0", "inputFontSize": "16px", "textareaBgColor": "#fff", "btnSaveFontSize": "12px",
			"textareaBorderRadius": "0", "uploadBgColor": "#fff", "textareaBorderStyle": "solid", "btnCancelWidth": "88px", "textareaHeight": "120px", "dateBgColor": "#fff",
			"btnSaveBorderRadius": "0", "uploadLableFontSize": "14px", "textareaBorderWidth": "1px", "inputLableColor": "rgba(0, 0, 0, 1)", "addEditBoxColor": "#fff",
			"dateIconFontSize": "14px", "btnSaveBgColor": "rgba(136, 172, 190, 1)", "uploadIconFontColor": "rgba(0, 0, 0, 1)", "textareaBorderColor": "rgba(112, 112, 112, 1)",
			"btnCancelBgColor": "rgba(235, 235, 235, 1)", "selectLableColor": "rgba(0, 0, 0, 1)", "btnSaveBorderStyle": "dashed", "dateBorderWidth": "1px",
			 "dateLableFontSize": "14px", "dateBorderRadius": "0", "btnCancelBorderStyle": "dashed", "selectLableFontSize": "14px", "selectBorderStyle": "solid", 
			 "selectIconFontColor": "rgba(0, 0, 0, 1)", "btnCancelHeight": "44px", "inputHeight": "40px", "btnCancelFontColor": "rgba(191, 191, 191, 1)", 
			 "dateBorderColor": "rgba(112, 112, 112, 1)", "dateIconFontColor": "rgba(0, 0, 0, 1)", "uploadBorderStyle": "solid", "dateBorderStyle": "solid", 
			 "dateLableColor": "#606266", "dateFontSize": "16px", "inputBorderWidth": "1px", "uploadIconFontSize": "28px", "selectHeight": "40px",
			 "inputFontColor": "rgba(0, 0, 0, 1)", "uploadHeight": "148px", "textareaLableColor": "rgba(0, 0, 0, 1)", "textareaLableFontSize": "14px",
			  "btnCancelFontSize": "12px", "inputBorderStyle": "solid", "btnCancelBorderRadius": "0", "inputBgColor": "#fff", "inputLableFontSize": "14px",
			   "uploadLableColor": "rgba(0, 0, 0, 1)", "uploadBorderRadius": "0", "btnSaveHeight": "44px", "selectBgColor": "#fff", "btnSaveWidth": "88px", 
			   "selectIconFontSize": "14px", "dateHeight": "40px", "selectBorderColor": "rgba(112, 112, 112, 1)", "inputBorderColor": "rgba(112, 112, 112, 1)", 
			   "uploadBorderColor": "rgba(112, 112, 112, 1)", "textareaFontColor": "rgba(0, 0, 0, 1)", "selectBorderWidth": "1px", "dateFontColor": "rgba(0, 0, 0, 1)",
			    "btnCancelBorderWidth": "4px", "uploadBorderWidth": "1px", "textareaFontSize": "14px", "selectBorderRadius": "0", "selectFontColor": "rgba(0, 0, 0, 1)", 
				"btnSaveBorderColor": "rgba(33, 71, 97, 1)", "btnSaveBorderWidth": "4px"
		}

	}
}
export default style;