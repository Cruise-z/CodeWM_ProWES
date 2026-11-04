"""
Protocol-level test for the snake game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, focusing on the interaction between
the main entry point and core game components.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision
from Main import main


def test_main_function_returns_string():
    """
    Test that the main function returns a string.
    
    This verifies the basic runtime wiring of the application.
    """
    # Mock pygame.init and pygame.quit to avoid actual pygame initialization
    with patch('pygame.init'), patch('pygame.quit'):
        # Mock the Game class to avoid actual game initialization
        with patch('python_snake_game.game.Game') as mock_game_class:
            # Create a mock game instance
            mock_game_instance = MagicMock()
            mock_game_instance.run_game.return_value = "Game Over"
            mock_game_class.return_value = mock_game_instance
            
            # Call main function
            result = main()
            
            # Verify result is a string
            assert isinstance(result, str)
            
            # Verify that pygame.init was called
            assert pygame.init.called
            
            # Verify that pygame.quit was called
            assert pygame.quit.called
            
            # Verify that Game was instantiated
            mock_game_class.assert_called_once()


def test_game_initialization():
    """
    Test that Game initializes correctly with default parameters.
    
    This verifies the core rule of game initialization.
    """
    # Create a game instance
    game = Game()
    
    # Verify game properties
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Verify snake initialization
    assert isinstance(game._snake, Snake)
    
    # Verify food initialization
    assert isinstance(game._food, Food)
    
    # Verify initial snake segments
    expected_segments = [(10, 7), (9, 7), (8, 7)]
    assert game._snake.segments == expected_segments
    
    # Verify initial direction
    assert game._snake._direction == (1, 0)


def test_snake_movement():
    """
    Test snake movement functionality.
    
    This verifies the core rule of snake movement.
    """
    # Create snake with initial position
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Move snake up
    snake.move((0, -1))
    expected_head = (5, 4)
    assert snake.head == expected_head
    
    # Move snake left
    snake.move((-1, 0))
    expected_head = (4, 4)
    assert snake.head == expected_head
    
    # Move snake down
    snake.move((0, 1))
    expected_head = (4, 5)
    assert snake.head == expected_head


def test_food_generation():
    """
    Test food generation functionality.
    
    This verifies the core rule of food generation.
    """
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10
    
    # Generate new food and verify it's still within bounds
    old_position = food.position
    food.generate_food()
    new_position = food.position
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10
    
    # Position should have changed (very unlikely to be the same)
    assert new_position != old_position


def test_wall_collision():
    """
    Test wall collision detection.
    
    This verifies the core rule of wall collision checking.
    """
    # Create snake at edge of grid
    snake = Snake([(0, 5)])  # Head at left edge
    
    # Check collision with left wall
    assert Collision.check_wall_collision(snake, 10, 10) is True
    
    # Create snake at valid position
    snake = Snake([(5, 5)])
    
    # Check no collision at valid position
    assert Collision.check_wall_collision(snake, 10, 10) is False
    
    # Create snake at top edge
    snake = Snake([(5, 0)])  # Head at top edge
    
    # Check collision with top wall
    assert Collision.check_wall_collision(snake, 10, 10) is True
    
    # Create snake at bottom edge
    snake = Snake([(5, 9)])  # Head at bottom edge
    
    # Check collision with bottom wall
    assert Collision.check_wall_collision(snake, 10, 10) is True


def test_self_collision():
    """
    Test self collision detection.
    
    This verifies the core rule of self collision checking.
    """
    # Create snake with self-collision (head at position 5,5, then segment at 5,5)
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Modify snake segments to create self collision at head
    snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head collides with segment
    
    # Check for self collision
    assert Collision.check_self_collision(snake) is True
    
    # Create snake without self collision
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Check no self collision
    assert Collision.check_self_collision(snake) is False


def test_food_collision():
    """
    Test food collision detection.
    
    This verifies the core rule of food collision checking.
    """
    # Create snake and food at same position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at same position as snake head
    
    # Check for food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Create snake and food at different positions
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (6, 5)  # Place food at different position
    
    # Check no food collision
    assert Collision.check_food_collision(snake, food) is False