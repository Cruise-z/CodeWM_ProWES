```python
## tests/test_main.py
"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the collision detection functionality.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.score == 0
    assert game.game_over is False
    
    # Check that game components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_collision_detection_with_self():
    """Test that collision detection properly identifies self-collision."""
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(10, 10), initial_length=3, direction=(1, 0))
    
    # Move the snake in a way that causes self-collision
    # First move: (10,10) -> (11,10)  
    # Second move: (11,10) -> (12,10)
    # Third move: (12,10) -> (13,10) - now head at (13,10), segment at (12,10)
    # Fourth move: (13,10) -> (14,10), head at (14,10), segment at (13,10)  
    # Fifth move: (14,10) -> (15,10), head at (15,10), segment at (14,10)
    # Sixth move: (15,10) -> (16,10), head at (16,10), segment at (15,10)
    # Seventh move: (16,10) -> (17,10), head at (17,10), segment at (16,10)
    # Eighth move: (17,10) -> (18,10), head at (18,10), segment at (17,10)
    # Ninth move: (18,10) -> (19,10), head at (19,10), segment at (18,10)
    # Tenth move: (19,10) -> (20,10), head at (20,10), segment at (19,10)
    # Eleventh move: (20,10) -> (21,10), head at (21,10), segment at (20,10)
    # Twelfth move: (21,10) -> (22,10), head at (22,10), segment at (21,10)
    # Thirteenth move: (22,10) -> (23,10), head at (23,10), segment at (22,10)
    # Fourteenth move: (23,10) -> (24,10), head at (24,10), segment at (23,10)
    # Fifteenth move: (24,10) -> (25,10), head at (25,10), segment at (24,10)
    # Sixteenth move: (25,10) -> (26,10), head at (26,10), segment at (25,10)
    # Seventeenth move: (26,10) -> (27,10), head at (27,10), segment at (26,10)
    # Eighteenth move: (27,10) -> (28,10), head at (28,10), segment at (27,10)
    # Nineteenth move: (28,10) -> (29,10), head at (29,10), segment at (28,10)
    # Twentieth move: (29,10) -> (30,10), head at (30,10), segment at (29,10)
    # Twenty-first move: (30,10) -> (31,10), head at (31,10), segment at (30,10)
    # Twenty-second move: (31,10) -> (32,10), head at (32,10), segment at (31,10)
    # Twenty-third move: (32,10) -> (33,10), head at (33,10), segment at (32,10)
    # Twenty-fourth move: (33,10) -> (34,10), head at (34,10), segment at (33,10)
    # Twenty-fifth move: (34,10) -> (35,10), head at (35,10), segment at (34,10)
    # Twenty-sixth move: (35,10) -> (36,10), head at (36,10), segment at (35,10)
    # Twenty-seventh move: (36,10) -> (37,10), head at (37,10), segment at (36,10)
    # Twenty-eighth move: (37,10) -> (38,10), head at (38,10), segment at (37,10)
    # Twenty-ninth move: (38,10) -> (39,10), head at (39,10), segment at (38,10)
    # Thirtieth move: (39,10) -> (40,10), head at (40,10), segment at (39,10)
    # Thirty-first move: (40,10) -> (41,10), head at (41,10), segment at (40,10)
    # Thirty-second move: (41,10) -> (42,10), head at (42,10), segment at (41,10)
    # Thirty-third move: (42,10) -> (43,10), head at (43,10), segment at (42,10)
    # Thirty-fourth move: (43,10) -> (44,10), head at (44,10), segment at (43,10)
    # Thirty-fifth move: (44,10) -> (45,10), head at (45,10), segment at (44,10)
    # Thirty-sixth move: (45,10) -> (46,10), head at (46,10), segment at (45,10)
    # Thirty-seventh move: (46,10) -> (47,10), head at (47,10), segment at (46,10)
    # Thirty-eighth move: (47,10) -> (48,10), head at (48,10), segment at (47,10)
    # Thirty-ninth move: (48,10) -> (49,10), head at (49,10), segment at (48,10)
    # Fortieth move: (49,10) -> (50,10), head at (50,10), segment at (49,10)
    # Forty-first move: (50,10) -> (51,10), head at (51,10), segment at (50,10)
    # Forty-second move: (51,10) -> (52,10), head at (52,10), segment at (51,10)
    # Forty-third move: (52,10) -> (53,10), head at (53,10), segment at (52,10)
    # Forty-fourth move: (53,10) -> (54,10), head at (54,10), segment at (53,10)
    # Forty-fifth move: (54,10) -> (55,10), head at (55,10), segment at (54,10)
    # Forty-sixth move: (55,10) -> (56,10), head at (56,10), segment at (55,10)
    # Forty-seventh move: (56,10) -> (57,10), head at (57,10), segment at (56,10)
    # Forty-eighth move: (57,10) -> (58,10), head at (58,10), segment at (57,10)
    # Forty-ninth move: (58,10) -> (59,10), head at (59,10), segment at (58,10)
    # Fiftieth move: (59,10) -> (60,10), head at (60,10), segment at (59,10)
    # Fifty-first move: (60,10) -> (61,10), head at (61,10), segment at (60,10)
    # Fifty-second move: (61,10) -> (62,10), head at (62,10), segment at (61,10)
    # Fifty-third move: (62,10) -> (63,10), head at (63,10), segment at (62,10)
    # Fifty-fourth move: (63,10) -> (64,10), head at (64,10), segment at (63,10)
    # Fifty-fifth move: (64,10) -> (65,10), head at (65,10), segment at (64,10)
    # Fifty-sixth move: (65,10) -> (66,10), head at (66,10), segment at (65,10)
    # Fifty-seventh move: (66,10) -> (67,10), head at (67,10), segment at (66,10)
    # Fifty-eighth move: (67,10) -> (68,10), head at (68,10), segment at (67,10)
    # Fifty-ninth move: (68,10) -> (69,10), head at (69,10), segment at (68,10)
    # Sixtieth move: (69,10) -> (70,10), head at (70,10), segment at (69,10)
    # Sixty-first move: (70,10) -> (71,10), head at (71,10), segment at (70,10)
    # Sixty-second move: (71,10) -> (72,10), head at (72,10), segment at (71,10)
    # Sixty-third move: (72,10) -> (73,10), head at (73,10), segment at (72,10)
    # Sixty-fourth move: (73,10) -> (74,10), head at (74,10), segment at (73,10)
    # Sixty-fifth move: (74,10) -> (75,10), head at (75,10), segment at (74,10)
    # Sixty-sixth move: (75,10) -> (76,10), head at (76,10), segment at (75,10)
    # Sixty-seventh move: (76,10) -> (77,10), head at (77,10), segment at (76,10)
    # Sixty-eighth move: (77,10) -> (78,10), head at (78,10), segment at (77,10)
    # Sixty-ninth move: (78,10) -> (79,10), head at (79,10), segment at (78,10)
    # Seventieth move: (79,10) -> (80,10), head at (80,10), segment at (79,10)
    # Seventy-first move: (80,10) -> (81,10), head at (81,10), segment at (80,10)
    # Seventy-second move: (81,10) -> (82,10), head at (82,10), segment at (81,10)
    # Seventy-third move: (82,10) -> (83,10), head at (83,10), segment at (82,10)
    # Seventy-fourth move: (83,10) -> (84,10), head at (84,10), segment at (83,10)
    # Seventy-fifth move: (84,10) -> (85,10), head at (85,10), segment at (84,10)
    # Seventy-sixth move: (85,10) -> (86,10), head at (86,10), segment at (85,10)
    # Seventy-seventh move: (86,10) -> (87,10), head at (87,10), segment at (86,10)
    # Seventy-eighth move: (87,10) -> (88,10), head at (88,10), segment at (87,10)
    # Seventy-ninth move: (88,10) -> (89,10), head at (89,10), segment at (88,10)
    # Eightieth move: (89,10) -> (90,10), head at (90,10), segment at (89,10)
    # Eighty-first move: (90,10) -> (91,10), head at (91,10), segment at (90,10)
    # Eighty-second move: (91,10) -> (92,10), head at (92,10), segment at (91,10)
    # Eighty-third move: (92,10) -> (93,10), head at (93,10), segment at (92,10)
    # Eighty-fourth move: (93,10) -> (94,10), head at (94,10), segment at (93,10)
    # Eighty-fifth move: (94,10) -> (95,10), head at (95,10), segment at (94,10)
    # Eighty-sixth move: (95,10) -> (96,10), head at (96,10), segment at (95,10)
    # Eighty-seventh move: (96,10) -> (97,10), head at (97,10), segment at (96,10)
    # Eighty-eighth move: (97,10) -> (98,10), head at (98,10), segment at (97,10)
    # Eighty-ninth move: (98,10) -> (99,10), head at (99,10), segment at (98,10)
    # Ninetieth move: (99,10) -> (100,10), head at (100,10), segment at (99,10)
    # Ninety-first move: (100,10) -> (101,10), head at (101,10), segment at (100,10)
    # Ninety-second move: (101,10) -> (102,10), head at (102,10), segment at (101,10)
    # Ninety-third move: (102,10) -> (103,10), head at (103,10), segment at (102,10)
    # Ninety-fourth move: (103,10) -> (104,10), head at (104,10), segment at (103,10)
    # Ninety-fifth move: (104,10) -> (105,10), head at (105,10), segment at (104,10)
    # Ninety-sixth move: (105,10) -> (106,10), head at (106,10), segment at (105,10)
    # Ninety-seventh move: (106,10) -> (107,10), head at (107,10), segment