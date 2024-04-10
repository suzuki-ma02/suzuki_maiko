"use strict";

Liferay.Loader.define("chatbot-view-web@1.0.0/lib/components/ChatMore", ['module', 'exports', 'require', 'chatbot-view-web$react'], function (module, exports, require) {
  var define = undefined;
  var global = window;
  {
    function _typeof(o) {
      "@babel/helpers - typeof";
      return _typeof = "function" == typeof Symbol && "symbol" == typeof Symbol.iterator ? function (o) {
        return typeof o;
      } : function (o) {
        return o && "function" == typeof Symbol && o.constructor === Symbol && o !== Symbol.prototype ? "symbol" : typeof o;
      }, _typeof(o);
    }
    Object.defineProperty(exports, "__esModule", {
      value: true
    });
    exports["default"] = void 0;
    var _react = _interopRequireWildcard(require("chatbot-view-web$react"));
    function _getRequireWildcardCache(e) {
      if ("function" != typeof WeakMap) return null;var r = new WeakMap(),
          t = new WeakMap();return (_getRequireWildcardCache = function _getRequireWildcardCache(e) {
        return e ? t : r;
      })(e);
    }
    function _interopRequireWildcard(e, r) {
      if (!r && e && e.__esModule) return e;if (null === e || "object" != _typeof(e) && "function" != typeof e) return { "default": e };var t = _getRequireWildcardCache(r);if (t && t.has(e)) return t.get(e);var n = { __proto__: null },
          a = Object.defineProperty && Object.getOwnPropertyDescriptor;for (var u in e) if ("default" !== u && {}.hasOwnProperty.call(e, u)) {
        var i = a ? Object.getOwnPropertyDescriptor(e, u) : null;i && (i.get || i.set) ? Object.defineProperty(n, u, i) : n[u] = e[u];
      }return n["default"] = e, t && t.set(e, n), n;
    }
    function _classCallCheck(instance, Constructor) {
      if (!(instance instanceof Constructor)) {
        throw new TypeError("Cannot call a class as a function");
      }
    }
    function _defineProperties(target, props) {
      for (var i = 0; i < props.length; i++) {
        var descriptor = props[i];descriptor.enumerable = descriptor.enumerable || false;descriptor.configurable = true;if ("value" in descriptor) descriptor.writable = true;Object.defineProperty(target, _toPropertyKey(descriptor.key), descriptor);
      }
    }
    function _createClass(Constructor, protoProps, staticProps) {
      if (protoProps) _defineProperties(Constructor.prototype, protoProps);if (staticProps) _defineProperties(Constructor, staticProps);Object.defineProperty(Constructor, "prototype", { writable: false });return Constructor;
    }
    function _toPropertyKey(t) {
      var i = _toPrimitive(t, "string");return "symbol" == _typeof(i) ? i : i + "";
    }
    function _toPrimitive(t, r) {
      if ("object" != _typeof(t) || !t) return t;var e = t[Symbol.toPrimitive];if (void 0 !== e) {
        var i = e.call(t, r || "default");if ("object" != _typeof(i)) return i;throw new TypeError("@@toPrimitive must return a primitive value.");
      }return ("string" === r ? String : Number)(t);
    }
    function _callSuper(t, o, e) {
      return o = _getPrototypeOf(o), _possibleConstructorReturn(t, _isNativeReflectConstruct() ? Reflect.construct(o, e || [], _getPrototypeOf(t).constructor) : o.apply(t, e));
    }
    function _possibleConstructorReturn(self, call) {
      if (call && (_typeof(call) === "object" || typeof call === "function")) {
        return call;
      } else if (call !== void 0) {
        throw new TypeError("Derived constructors may only return object or undefined");
      }return _assertThisInitialized(self);
    }
    function _assertThisInitialized(self) {
      if (self === void 0) {
        throw new ReferenceError("this hasn't been initialised - super() hasn't been called");
      }return self;
    }
    function _isNativeReflectConstruct() {
      try {
        var t = !Boolean.prototype.valueOf.call(Reflect.construct(Boolean, [], function () {}));
      } catch (t) {}return (_isNativeReflectConstruct = function _isNativeReflectConstruct() {
        return !!t;
      })();
    }
    function _getPrototypeOf(o) {
      _getPrototypeOf = Object.setPrototypeOf ? Object.getPrototypeOf.bind() : function _getPrototypeOf(o) {
        return o.__proto__ || Object.getPrototypeOf(o);
      };return _getPrototypeOf(o);
    }
    function _inherits(subClass, superClass) {
      if (typeof superClass !== "function" && superClass !== null) {
        throw new TypeError("Super expression must either be null or a function");
      }subClass.prototype = Object.create(superClass && superClass.prototype, { constructor: { value: subClass, writable: true, configurable: true } });Object.defineProperty(subClass, "prototype", { writable: false });if (superClass) _setPrototypeOf(subClass, superClass);
    }
    function _setPrototypeOf(o, p) {
      _setPrototypeOf = Object.setPrototypeOf ? Object.setPrototypeOf.bind() : function _setPrototypeOf(o, p) {
        o.__proto__ = p;return o;
      };return _setPrototypeOf(o, p);
    }
    var historyItem = null;
    var ChatMore = exports["default"] = /*#__PURE__*/function (_Component) {
      function ChatMore() {
        var _this;
        _classCallCheck(this, ChatMore);
        _this = _callSuper(this, ChatMore);
        _this.state = {
          display: "none",
          left: 0,
          top: 0,
          chatId: 0,
          title: ""
        };
        return _this;
      }
      _inherits(ChatMore, _Component);
      return _createClass(ChatMore, [{
        key: "displayChatMore",
        value: function displayChatMore(item, left, top, chatId, title) {
          this.setState({
            display: "",
            left: left,
            top: top,
            chatId: chatId,
            title: title
          });
          historyItem = item;
        }
      }, {
        key: "hideChatMore",
        value: function hideChatMore() {
          this.setState({
            display: "none"
          });
        }
      }, {
        key: "deleteChat",
        value: function deleteChat(chatId, title) {
          var _this2 = this;
          var isConfirm = confirm(Liferay.Language.get('are-you-sure-to-delete-chat').replace("{0}", title));
          if (isConfirm) {
            this.hideChatMore();
            Liferay.Service('/comture.chat/delete-chat-and-messages', {
              chatId: chatId
            }, function (deleteSuccess) {
              if (deleteSuccess) {
                _this2.props.refreshHistoryChats();
                var _this2$props = _this2.props,
                    currentChatId = _this2$props.currentChatId,
                    newChat = _this2$props.newChat;
                if (chatId == currentChatId) newChat();
              }
            });
          }
        }
      }, {
        key: "editChatTitle",
        value: function editChatTitle(chatId, title) {
          this.hideChatMore();
          historyItem.setState({
            edit: true
          });
          this.props.setEditingItem(historyItem);
        }
      }, {
        key: "render",
        value: function render() {
          var _this3 = this;
          var _this$state = this.state,
              chatId = _this$state.chatId,
              title = _this$state.title,
              left = _this$state.left,
              top = _this$state.top,
              display = _this$state.display;
          return (/*#__PURE__*/_react["default"].createElement("div", {
              className: "dropdown-menu dropdown-menu-indicator-start show chat-more",
              style: {
                display: display,
                left: left,
                top: top
              }
            }, /*#__PURE__*/_react["default"].createElement("ul", {
              className: "list-unstyled"
            }, /*#__PURE__*/_react["default"].createElement("li", null, /*#__PURE__*/_react["default"].createElement("a", {
              className: "dropdown-item edit-chat-btn",
              href: "javascript:void(0);",
              onClick: function onClick() {
                return _this3.editChatTitle(chatId, title);
              }
            }, Liferay.Language.get('edit-chat-title'))), /*#__PURE__*/_react["default"].createElement("li", {
              className: "dropdown-divider"
            }), /*#__PURE__*/_react["default"].createElement("li", null, /*#__PURE__*/_react["default"].createElement("a", {
              className: "dropdown-item",
              href: "javascript:void(0);",
              onClick: function onClick() {
                return _this3.deleteChat(chatId, title);
              }
            }, Liferay.Language.get('delete-chat')))))
          );
        }
      }]);
    }(_react.Component);
    //# sourceMappingURL=ChatMore.js.map
  }
});
//# sourceMappingURL=ChatMore.js.map