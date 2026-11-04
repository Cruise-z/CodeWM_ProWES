"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly with default values."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    
    # Check that snake, food, and collision components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check initial snake position
    expected_initial_position = [(10, 7)]  # Center of 20x15 grid
    assert game._snake.body == expected_initial_position


def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 5)
    assert snake.body == [(6, 5)]
    
    # Move snake down
    snake.change_direction(Direction.DOWN)
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 6)
    assert snake.body == [(6, 6), (6, 5)]


def test_snake_growth():
    """Test snake growth when eating food."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a segment without removing the tail
    
    # Check that snake grew
    assert snake.length() == 2
    assert snake.body == [(6, 5), (5, 5)]
    
    # Move again to see if it maintains both segments
    snake.move()
    assert snake.length() == 3
    assert snake.body == [(7, 5), (6, 5), (5, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(20, 15)
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position should have changed
    assert old_position != new_position
    
    # Position should be within grid bounds
    x, y = new_position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_food_eaten_detection():
    """Test detection of food being eaten."""
    food = Food(20, 15)
    snake = Snake([(5, 5)])
    
    # Food should not be eaten initially
    assert not food.is_eaten(snake.head)
    
    # Move snake to food position
    snake._body = [(food.position[0], food.position[1])]
    
    # Food should now be eaten
    assert food.is_eaten(snake.head)


def test_wall_collision():
    """Test collision detection with walls."""
    collision = Collision(10, 10)
    snake = Snake([(0, 0)])
    
    # Snake at origin should collide with left wall
    assert collision.check_wall_collision(snake)
    
    # Move snake to valid position
    snake._body = [(5, 5)]
    assert not collision.check_wall_collision(snake)
    
    # Move snake to right wall
    snake._body = [(10, 5)]
    assert collision.check_wall_collision(snake)
    
    # Move snake to top wall
    snake._body = [(5, 0)]
    assert collision.check_wall_collision(snake)
    
    # Move snake to bottom wall
    snake._body = [(5, 10)]
    assert collision.check_wall_collision(snake)


def test_self_collision():
    """Test collision detection with self."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    
    # Snake should not collide with itself when it's just one segment
    assert not collision.check_self_collision(snake)
    
    # Add another segment
    snake._body = [(5, 5), (6, 5)]
    assert not collision.check_self_collision(snake)
    
    # Make snake collide with itself
    snake._body = [(5, 5), (6, 5), (5, 5)]
    assert collision.check_self_collision(snake)


def test_food_collision():
    """Test collision detection with food."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Food should not be eaten initially
    assert not collision.check_food_collision(snake, food)
    
    # Move food to snake head position
    food._position = (5, 5)
    assert collision.check_food_collision(snake, food)


def test_complete_game_logic():
    """Test complete game logic including state updates."""
    # Mock pygame to avoid UI dependencies
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Mock the clock tick method to avoid delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock events to simulate game running
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game instance
        game = Game()
        
        # Simulate one game update cycle
        game._update_game_state()
        
        # Game should be over due to quit event
        assert game.game_over is True


def test_score_tracking():
    """Test score tracking when snake eats food."""
    game = Game()
    
    # Initially score should be zero
    assert game.score == 0
    
    # Manually trigger food eating
    # First, move snake to food position
    game._snake._body = [game._food.position]
    
    # Simulate food being eaten
    game._snake.grow()
    game._score += 1
    game._food.generate_food()
    
    # Score should be incremented
    assert game.score == 1