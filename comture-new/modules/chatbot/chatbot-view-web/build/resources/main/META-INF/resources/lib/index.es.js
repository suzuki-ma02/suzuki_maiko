"use strict";

Liferay.Loader.define("chatbot-view-web@1.0.0/lib/index.es", ['module', 'exports', 'require', 'chatbot-view-web$react', 'chatbot-view-web$react-dom', './App', './AppPage'], function (module, exports, require) {
  var define = undefined;
  var global = window;
  {
    Object.defineProperty(exports, "__esModule", {
      value: true
    });
    exports["default"] = _default;
    var _react = _interopRequireDefault(require("chatbot-view-web$react"));
    var _reactDom = _interopRequireDefault(require("chatbot-view-web$react-dom"));
    var _App = _interopRequireDefault(require("./App"));
    var _AppPage = _interopRequireDefault(require("./AppPage"));
    function _interopRequireDefault(obj) {
      return obj && obj.__esModule ? obj : { "default": obj };
    }
    function _extends() {
      _extends = Object.assign ? Object.assign.bind() : function (target) {
        for (var i = 1; i < arguments.length; i++) {
          var source = arguments[i];for (var key in source) {
            if (Object.prototype.hasOwnProperty.call(source, key)) {
              target[key] = source[key];
            }
          }
        }return target;
      };return _extends.apply(this, arguments);
    }
    function _default(elementId, propsMap) {
      var _this = this;
      if (!propsMap.isPage) _reactDom["default"].render( /*#__PURE__*/_react["default"].createElement(_react["default"].StrictMode, null, /*#__PURE__*/_react["default"].createElement(_App["default"], _extends({}, propsMap, {
        ref: function ref(c) {
          return _this.chatApp = c;
        }
      }))), document.getElementById(elementId));else _reactDom["default"].render( /*#__PURE__*/_react["default"].createElement(_react["default"].StrictMode, null, /*#__PURE__*/_react["default"].createElement(_AppPage["default"], _extends({}, propsMap, {
        ref: function ref(c) {
          return _this.chatApp = c;
        }
      }))), document.getElementById(elementId));
      return this.chatApp;
    }
    //# sourceMappingURL=index.es.js.map
  }
});
//# sourceMappingURL=index.es.js.map