"use strict";

Liferay.Loader.define("chatbot-view-web@1.0.0/lib/components/ChatHeader", ['module', 'exports', 'require', 'chatbot-view-web$react', './HistoryItem', './ChatMore'], function (module, exports, require) {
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
    var _HistoryItem = _interopRequireDefault(require("./HistoryItem"));
    var _ChatMore = _interopRequireDefault(require("./ChatMore"));
    function _interopRequireDefault(obj) {
      return obj && obj.__esModule ? obj : { "default": obj };
    }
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
    var ChatHeader = exports["default"] = /*#__PURE__*/function (_Component) {
      function ChatHeader() {
        var _this;
        _classCallCheck(this, ChatHeader);
        _this = _callSuper(this, ChatHeader);
        _this.state = {
          displayHistory: 'none',
          isInitedHistory: false
        };
        return _this;
      }
      _inherits(ChatHeader, _Component);
      return _createClass(ChatHeader, [{
        key: "smallFull",
        value: function smallFull() {
          this.props.smallFull();
        }
      }, {
        key: "closeChat",
        value: function closeChat() {
          this.props.closeChat();
        }
      }, {
        key: "handleMoveMouseDown",
        value: function handleMoveMouseDown() {
          var _event$target = event.target,
              classList = _event$target.classList,
              tagName = _event$target.tagName;
          if (classList.contains("card-header") || tagName == "H5") {
            var _event = event,
                pageX = _event.pageX,
                pageY = _event.pageY;
            this.props.handleMoveMouseDown(pageX, pageY);
          }
        }
      }, {
        key: "newChat",
        value: function newChat() {
          this.props.newChat();
        }
      }, {
        key: "openDetail",
        value: function openDetail(chatId) {
          this.props.openDetail(chatId);
          this.setState({
            displayHistory: "none"
          });
        }
      }, {
        key: "displayChatMore",
        value: function displayChatMore(item, btnLeft, btnTop, chatId, title) {
          var _this$dropdownDiv$get = this.dropdownDiv.getBoundingClientRect(),
              divLeft = _this$dropdownDiv$get.left,
              divTop = _this$dropdownDiv$get.top;

          this.chatMore.displayChatMore(item, btnLeft - divLeft + 20, btnTop - divTop - 15, chatId, title);
        }
      }, {
        key: "setEditingItem",
        value: function setEditingItem(editingItem) {
          this.setState({
            editingItem: editingItem
          });
        }
      }, {
        key: "displayHistory",
        value: function displayHistory() {
          var displayHistory = this.state.displayHistory;
          if (displayHistory == "none") {
            if (!this.state.isInitedHistory) {
              this.setState({
                isInitedHistory: true
              });
              this.props.refreshHistoryChats();
            }
            this.setState({
              displayHistory: ""
            });
          } else {
            this.setState({
              displayHistory: "none"
            });
          }
        }
      }, {
        key: "darkLight",
        value: function darkLight() {
          this.props.darkLight();
        }
      }, {
        key: "render",
        value: function render() {
          var _this2 = this;
          var _this$props = this.props,
              chatTitle = _this$props.chatTitle,
              isFull = _this$props.isFull,
              historyChats = _this$props.historyChats,
              currentChatId = _this$props.currentChatId,
              darkClass = _this$props.darkClass;
          var displayHistory = this.state.displayHistory;
          var displayNewChat = "none";
          var displayHistoryClass = "";
          if (currentChatId) displayNewChat = "";
          if (displayHistory == "") displayHistoryClass = "display-history";
          return (/*#__PURE__*/_react["default"].createElement("div", {
              className: "title card-header d-flex justify-content-between align-items-center p-3 " + darkClass,
              onMouseDown: function onMouseDown() {
                return _this2.handleMoveMouseDown();
              }
            }, /*#__PURE__*/_react["default"].createElement("div", {
              className: "dropdown",
              ref: function ref(c) {
                return _this2.dropdownDiv = c;
              }
            }, /*#__PURE__*/_react["default"].createElement("button", {
              onClick: function onClick() {
                return _this2.displayHistory();
              },
              className: "btn btn-primary btn-sm " + displayHistoryClass + " " + darkClass,
              ref: function ref(c) {
                return _this2.displayHistoryBtn = c;
              },
              "data-mdb-ripple-color": "dark"
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: "icon-time"
            })), /*#__PURE__*/_react["default"].createElement("button", {
              onClick: function onClick() {
                return _this2.newChat();
              },
              className: "addChat btn btn-primary btn-sm " + darkClass,
              "data-mdb-ripple-color": "dark",
              style: {
                display: displayNewChat
              }
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: "icon-plus"
            })), /*#__PURE__*/_react["default"].createElement("div", {
              className: "dropdown-menu show chat-history",
              style: {
                display: displayHistory
              }
            }, /*#__PURE__*/_react["default"].createElement("ul", {
              className: "list-unstyled",
              id: "historySort"
            }, historyChats.map(function (chat) {
              return (/*#__PURE__*/_react["default"].createElement(_HistoryItem["default"], {
                  key: chat.chatId,
                  chat: chat,
                  darkClass: darkClass,
                  openDetail: function openDetail(chatId) {
                    return _this2.openDetail(chatId);
                  },
                  displayChatMore: function displayChatMore(item, btnLeft, btnTop, chatId, title) {
                    return _this2.displayChatMore(item, btnLeft, btnTop, chatId, title);
                  },
                  setEditingItem: function setEditingItem(item) {
                    return _this2.setEditingItem(item);
                  },
                  isShowDetail: chat.chatId == currentChatId
                })
              );
            }))), /*#__PURE__*/_react["default"].createElement(_ChatMore["default"], {
              ref: function ref(c) {
                return _this2.chatMore = c;
              },
              refreshHistoryChats: function refreshHistoryChats() {
                return _this2.props.refreshHistoryChats();
              },
              setEditingItem: function setEditingItem(editingItem) {
                return _this2.setEditingItem(editingItem);
              },
              newChat: function newChat() {
                return _this2.newChat();
              },
              currentChatId: currentChatId,
              darkClass: darkClass
            })), /*#__PURE__*/_react["default"].createElement("h5", {
              className: "mb-0 " + darkClass
            }, chatTitle), /*#__PURE__*/_react["default"].createElement("div", {
              style: {
                display: "flex"
              }
            }, /*#__PURE__*/_react["default"].createElement("button", {
              className: "darkLight btn btn-primary btn-sm modal-fullscreen " + darkClass,
              "data-mdb-ripple-color": "dark",
              onClick: function onClick() {
                return _this2.darkLight();
              }
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: darkClass == "chat-dark" ? "icon-sun" : "icon-moon"
            })), /*#__PURE__*/_react["default"].createElement("button", {
              className: "big btn btn-primary btn-sm modal-fullscreen " + darkClass,
              "data-mdb-ripple-color": "dark",
              onClick: function onClick() {
                return _this2.smallFull();
              }
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: isFull ? "icon-resize-small" : "icon-resize-full"
            })), /*#__PURE__*/_react["default"].createElement("button", {
              className: "closeChat btn btn-primary btn-sm " + darkClass,
              "data-mdb-ripple-color": "dark",
              onClick: function onClick() {
                return _this2.closeChat();
              }
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: "icon-remove"
            }))))
          );
        }
      }]);
    }(_react.Component);
    //# sourceMappingURL=ChatHeader.js.map
  }
});
//# sourceMappingURL=ChatHeader.js.map