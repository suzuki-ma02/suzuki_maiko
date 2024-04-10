"use strict";

Liferay.Loader.define("chatbot-view-web@1.0.0/lib/components/HistoryItem", ['module', 'exports', 'require', 'chatbot-view-web$react'], function (module, exports, require) {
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
    var HistoryItem = exports["default"] = /*#__PURE__*/function (_Component) {
      function HistoryItem(props) {
        var _this;
        _classCallCheck(this, HistoryItem);
        _this = _callSuper(this, HistoryItem, [props]);
        var _props$chat = props.chat,
            chatId = _props$chat.chatId,
            title = _props$chat.title;
        _this.state = {
          hover: false,
          edit: false,
          chatId: chatId,
          title: title
        };
        return _this;
      }
      _inherits(HistoryItem, _Component);
      return _createClass(HistoryItem, [{
        key: "openDetail",
        value: function openDetail(chatId) {
          this.props.openDetail(chatId);
        }
      }, {
        key: "handleMouseEnter",
        value: function handleMouseEnter() {
          this.setState({
            hover: true
          });
        }
      }, {
        key: "handleMouseLeave",
        value: function handleMouseLeave() {
          this.setState({
            hover: false
          });
        }
      }, {
        key: "displayChatMore",
        value: function displayChatMore(chatId, title) {
          if (event.target.tagName != "svg") {
            var _event$target$parentN = event.target.parentNode.getBoundingClientRect(),
                left = _event$target$parentN.left,
                top = _event$target$parentN.top;
            this.props.displayChatMore(this, left, top, chatId, title);
          } else {
            var _event$target$getBoun = event.target.getBoundingClientRect(),
                _left = _event$target$getBoun.left,
                _top = _event$target$getBoun.top;
            this.props.displayChatMore(this, _left, _top, chatId, title);
          }
        }
      }, {
        key: "saveTitle",
        value: function saveTitle(title) {
          var _this2 = this;
          Liferay.Service('/comture.chat/edit-title', {
            chatId: this.state.chatId,
            title: title
          }, function (editSuccess) {
            if (editSuccess) _this2.setState({
              edit: false,
              title: title
            });
          });
        }
      }, {
        key: "handleKeyDown",
        value: function handleKeyDown() {
          if (event.keyCode == 13) {
            event.preventDefault();
            var _event = event,
                target = _event.target;
            var value = target.value,
                defaultValue = target.defaultValue;
            if (value && value.trim() != "") {
              if (value != defaultValue) {
                if (value.length > 75) {
                  alert(Liferay.Language.get('please-enter-a-title-within-75-characters'));
                  target.focus();
                } else {
                  this.saveTitle(value);
                  this.props.setEditingItem(null);
                }
              } else {
                this.setState({
                  edit: false
                });
                this.props.setEditingItem(null);
              }
            } else {
              alert(Liferay.Language.get('please-enter-chat-title'));
              target.value = defaultValue;
              target.focus();
            }
          }
        }
      }, {
        key: "render",
        value: function render() {
          var _this3 = this;
          var _this$state = this.state,
              hover = _this$state.hover,
              edit = _this$state.edit,
              chatId = _this$state.chatId,
              title = _this$state.title;
          var isShowDetail = this.props.isShowDetail;
          var displayThreeDot = "";
          var backgroundColor = "#F0F5FF";
          if (!hover) displayThreeDot = "none";
          if (!isShowDetail) backgroundColor = "#FFF";
          if (edit) {
            return (/*#__PURE__*/_react["default"].createElement("li", {
                className: "dropdown-item edit-chat",
                style: {
                  backgroundColor: backgroundColor
                }
              }, /*#__PURE__*/_react["default"].createElement("textarea", {
                ref: function ref(c) {
                  return _this3.textarea = c;
                },
                defaultValue: title,
                autoFocus: true,
                onKeyDown: function onKeyDown() {
                  return _this3.handleKeyDown();
                }
              }))
            );
          } else {
            return (/*#__PURE__*/_react["default"].createElement("li", {
                className: "dropdown-item sort-info",
                "data-chat-id": chatId,
                onMouseEnter: function onMouseEnter() {
                  return _this3.handleMouseEnter();
                },
                onMouseLeave: function onMouseLeave() {
                  return _this3.handleMouseLeave();
                },
                style: {
                  backgroundColor: backgroundColor
                }
              }, /*#__PURE__*/_react["default"].createElement("span", {
                title: title,
                onClick: function onClick() {
                  return _this3.openDetail(chatId);
                }
              }, title), /*#__PURE__*/_react["default"].createElement("span", {
                style: {
                  display: displayThreeDot
                },
                className: "three-dot"
              }, /*#__PURE__*/_react["default"].createElement("svg", {
                onClick: function onClick() {
                  return _this3.displayChatMore(chatId, title);
                },
                width: "15",
                height: "15",
                viewBox: "0 0 25 25",
                fill: "none",
                xmlns: "http://www.w3.org/2000/svg",
                className: "icon-md"
              }, /*#__PURE__*/_react["default"].createElement("path", {
                fillRule: "evenodd",
                clipRule: "evenodd",
                d: "M3 12C3 10.8954 3.89543 10 5 10C6.10457 10 7 10.8954 7 12C7 13.1046 6.10457 14 5 14C3.89543 14 3 13.1046 3 12ZM10 12C10 10.8954 10.8954 10 12 10C13.1046 10 14 10.8954 14 12C14 13.1046 13.1046 14 12 14C10.8954 14 10 13.1046 10 12ZM17 12C17 10.8954 17.8954 10 19 10C20.1046 10 21 10.8954 21 12C21 13.1046 20.1046 14 19 14C17.8954 14 17 13.1046 17 12Z",
                fill: "currentColor"
              }))))
            );
          }
        }
      }]);
    }(_react.Component);
    //# sourceMappingURL=HistoryItem.js.map
  }
});
//# sourceMappingURL=HistoryItem.js.map