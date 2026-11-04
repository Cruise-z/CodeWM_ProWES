"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(grid_width=10, grid_height=10)
    
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5), (4, 5), (3, 5)]
    
    # Move snake right
    snake.move()
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5), (5, 5), (4, 5)]
    
    # Change direction and move
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.head == (6, 4)
    assert snake.segments == [(6, 4), (6, 5), (5, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(grid_width=10, grid_height=10)
    
    # Food should be generated at initialization
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # New position should be different (very unlikely to be the same)
    assert old_position != food.position


def test_collision_detection():
    """Test collision detection logic."""
    # Create a snake and food at known positions
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)  # Place food at snake head
    
    # Check collision results
    result = Collision.check_collision(snake, food, 10, 10)
    
    expected = {
        "head_collision": False,  # Head doesn't collide with body (it's alone)
        "food_collision": True,   # Head collides with food
        "wall_collision": False   # No wall collision
    }
    
    assert result == expected
    
    # Test wall collision
    snake_wall = Snake([(-1, 5)])  # Snake head outside left wall
    result_wall = Collision.check_collision(snake_wall, food, 10, 10)
    
    assert result_wall["wall_collision"] is True


def test_game_over_condition():
    """Test game over conditions."""
    # Test wall collision
    snake = Snake([(-1, 5)])  # Snake head outside wall
    food = Food()
    result = Collision.check_collision(snake, food, 10, 10)
    assert Collision.check_game_over(result) is True
    
    # Test head collision with body
    snake_body = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    result_body = Collision.check_collision(snake_body, food, 10, 10)
    assert Collision.check_game_over(result_body) is True


def test_main_function_runtime_wiring():
    """Test that main function can be called without errors."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock clock.tick to prevent actual delay
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event handling to simulate game exit
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Mock the game instance
        with patch('python_snake_game.game.Game') as mock_game_class:
            mock_game_instance = MagicMock()
            mock_game_class.return_value = mock_game_instance
            
            # Import and test main function
            from Main import main
            
            # Call main function
            result = main()
            
            # Verify result
            assert result == "success"