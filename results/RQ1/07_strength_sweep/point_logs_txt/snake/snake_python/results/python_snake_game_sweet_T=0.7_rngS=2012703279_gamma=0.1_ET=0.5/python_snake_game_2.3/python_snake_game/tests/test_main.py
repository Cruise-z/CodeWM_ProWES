"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the game components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Tuple

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Check that the game components were initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Create a snake with a known initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Store the initial head position
    initial_head = snake.head
    
    # Move the snake right
    snake.move((1, 0))
    
    # Check that the head moved correctly
    assert snake.head == (initial_head[0] + 1, initial_head[1])
    
    # Check that the body shifted correctly
    expected_body = [(6, 5), (5, 5), (4, 5)]
    assert list(snake.body) == expected_body


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake with a known initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Store the initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the body length increased
    assert len(snake.body) == initial_length + 1
    
    # Check that the new segment was added at the tail
    assert snake.body[-1] == initial_position[-1]


def test_food_generation():
    """Test that food is generated at valid positions."""
    # Create food with a known grid size
    grid_size = (10, 10)
    food = Food(grid_size)
    
    # Check that food position is within grid boundaries
    pos = food.position
    assert 0 <= pos[0] < grid_size[0]
    assert 0 <= pos[1] < grid_size[1]
    
    # Generate new food and check again
    food.generate_food()
    pos = food.position
    assert 0 <= pos[0] < grid_size[0]
    assert 0 <= pos[1] < grid_size[1]


def test_collision_detection():
    """Test collision detection logic."""
    # Create game components
    grid_size = (10, 10)
    collision = Collision(grid_size)
    
    # Test collision with food (should be true when head is at food position)
    snake = Snake([(5, 5)])
    food = Food(grid_size)
    food._position = (5, 5)  # Place food where snake head is
    
    assert collision.check_collision(snake, food) == True
    
    # Test wall collision (should be true when head goes out of bounds)
    snake_out_of_bounds = Snake([(0, 0)])
    snake_out_of_bounds._direction = (-1, 0)  # Move left from edge
    snake_out_of_bounds.move((-1, 0))  # Move snake
    
    assert collision.check_wall_collision(snake_out_of_bounds) == True
    
    # Test self collision (should be true when head touches body)
    snake_self_collision = Snake([(5, 5), (6, 5), (7, 5)])
    snake_self_collision._direction = (0, 1)  # Move down
    snake_self_collision.move((0, 1))  # Move snake
    
    # Head should now be at (5, 6) which is not touching body yet
    assert collision.check_self_collision(snake_self_collision) == False
    
    # Move snake to make head touch body
    snake_self_collision.move((0, 1))  # Move snake again
    assert collision.check_self_collision(snake_self_collision) == True


def test_game_integration():
    """Test integration of core game components in a minimal scenario."""
    # Mock pygame to avoid initializing display during tests
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):

        # Create a simple game
        game = Game(grid_size=(10, 10), initial_snake_position=[(5, 5), (4, 5), (3, 5)])
        
        # Verify initial state
        assert game.score == 0
        assert not game._game_over
        assert game._snake.head == (5, 5)
        
        # Simulate snake eating food
        # Move snake to food position
        game._snake.move((0, 1))  # Move up to (5, 6)
        game._snake.move((0, 1))  # Move up to (5, 7)
        game._snake.move((0, 1))  # Move up to (5, 8)
        game._snake.move((0, 1))  # Move up to (5, 9)
        
        # Place food at snake head position
        game._food._position = (5, 9)
        
        # Check that collision occurs
        assert game._collision.check_collision(game._snake, game._food) == True
        
        # Grow snake and generate new food
        original_length = len(game._snake.body)
        game._snake.grow()
        assert len(game._snake.body) == original_length + 1
        
        # Check that score increased
        assert game.score == 1
        
        # Test wall collision
        game._snake = Snake([(0, 0)])
        game._snake._direction = (-1, 0)  # Move left from edge
        game._snake.move((-1, 0))
        assert game._collision.check_wall_collision(game._snake) == True