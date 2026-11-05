"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_speed == 100


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (10, 7)
    snake = Snake(initial_pos, 3)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Right direction


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(20, 15)
    
    assert food.position[0] >= 0
    assert food.position[0] < 20
    assert food.position[1] >= 0
    assert food.position[1] < 15


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(20, 15)
    
    assert collision._grid_width == 20
    assert collision._grid_height == 15


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((10, 7), 3)
    initial_body = snake.body.copy()
    
    snake.move()
    
    # Head should have moved
    assert snake.head == (11, 7)
    # Body should have shifted
    assert len(snake.body) == 3
    assert snake.body[0] == (11, 7)
    assert snake.body[1] == (10, 7)
    assert snake.body[2] == (9, 7)


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((10, 7), 3)
    initial_length = len(snake.body)
    
    snake.grow()
    snake.move()
    
    # Should have grown by one
    assert len(snake.body) == initial_length + 1
    assert snake.head == (11, 7)


def test_food_generation():
    """Test that food can be generated."""
    food = Food(20, 15)
    snake_body = [(10, 7), (9, 7), (8, 7)]
    
    # Mock the random generation to ensure different position
    with patch('random.randint') as mock_randint:
        mock_randint.side_effect = [5, 5, 6, 6]  # First call returns 5,5, second call returns 6,6
        food.generate_food(snake_body)
        
        # Should generate a position not in snake body
        assert food.position == (6, 6)


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    
    # Test collision with walls
    assert collision.check_wall_collision((-1, 5)) is True
    assert collision.check_wall_collision((10, 5)) is True
    assert collision.check_wall_collision((5, -1)) is True
    assert collision.check_wall_collision((5, 10)) is True
    
    # Test no collision
    assert collision.check_wall_collision((5, 5)) is False


def test_self_collision():
    """Test self collision detection."""
    collision = Collision(10, 10)
    snake_body = [(5, 5), (4, 5), (3, 5)]
    
    # Test collision with self
    assert collision.check_self_collision((5, 5), snake_body) is True
    
    # Test no collision
    assert collision.check_self_collision((6, 5), snake_body) is False


def test_food_collision():
    """Test food collision detection."""
    collision = Collision(10, 10)
    
    # Test collision with food
    assert collision.check_food_collision((5, 5), (5, 5)) is True
    
    # Test no collision
    assert collision.check_food_collision((5, 5), (6, 6)) is False


def test_game_over_conditions():
    """Test that game over conditions work properly."""
    game = Game(10, 10, (5, 5), 3, 100)
    
    # Mock the collision detection to force game over
    with patch.object(game._collision, 'check_wall_collision', return_value=True):
        result = game.run_game()
        assert result == "game_over"
        assert game.game_over is True


def test_score_tracking():
    """Test that score is tracked correctly."""
    game = Game(10, 10, (5, 5), 3, 100)
    
    # Mock food collision to increase score
    with patch.object(game._collision, 'check_food_collision', return_value=True):
        with patch.object(game._food, 'generate_food'):
            # Mock the snake head and food position to match
            original_head = game._snake.head
            original_food = game._food.position
            
            # Set up mock values
            game._snake._body[0] = (5, 5)  # Snake head position
            game._food._position = (5, 5)  # Food position
            
            # Perform a move that would trigger collision
            game._snake.move()
            
            # Score should have increased
            assert game.score == 1