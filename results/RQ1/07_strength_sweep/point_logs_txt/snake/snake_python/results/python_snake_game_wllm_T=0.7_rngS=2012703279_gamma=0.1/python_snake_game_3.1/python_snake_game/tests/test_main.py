"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import sys
import pygame
from unittest.mock import patch, MagicMock

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False
    
    # Verify game entities are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify snake starts at correct position
    expected_start_pos = (400, 300)  # screen_width // 2, screen_height // 2
    assert game.snake.head == expected_start_pos


def test_snake_movement():
    """Test that the Snake class can move in different directions."""
    # Create a snake at origin
    snake = Snake((0, 0), 20)
    
    # Test initial direction is right
    assert snake.direction == (1, 0)
    
    # Move snake and verify position changes
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Head should have moved 20 pixels to the right
    assert new_head == (20, 0)
    
    # Change direction to up and move
    snake.change_direction((0, -1))
    snake.move()
    new_head = snake.head
    
    # Head should have moved 20 pixels up
    assert new_head == (20, -20)


def test_food_generation():
    """Test that Food class generates valid positions."""
    # Create food instance
    food = Food(20, 800, 600)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food and verify it's valid
    snake_segments = [(0, 0), (20, 0), (40, 0)]
    new_position = food.generate_food(snake_segments)
    
    # New position should not overlap with snake segments
    assert new_position not in snake_segments
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_collision_detection():
    """Test that Collision class works correctly."""
    # Create collision detector
    collision = Collision(800, 600, 20)
    
    # Test wall collision - inside bounds
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((810, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 610))
    
    # Test self collision - no collision case
    segments = [(100, 100), (80, 100), (60, 100)]
    assert not collision.check_self_collision((100, 100), segments)
    
    # Test self collision - collision case
    segments = [(100, 100), (80, 100), (100, 100)]  # Head overlaps with body
    assert collision.check_self_collision((100, 100), segments)
    
    # Test food collision - no collision
    assert not collision.check_food_collision((100, 100), (200, 200))
    
    # Test food collision - collision
    assert collision.check_food_collision((100, 100), (100, 100))


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Create a game instance
    game = Game()
    
    # Test wall collision triggers game over
    # Move snake to hit wall
    game.snake = Snake((0, 0), 20)
    game.snake.change_direction((0, -1))  # Move up
    game.snake.move()  # Move into wall
    
    # Update game state to trigger collision check
    game.update()
    
    # Game should be over due to wall collision
    assert game.game_over is True
    
    # Reset game for next test
    game.restart_game()
    
    # Test self collision triggers game over
    # Create a snake that will collide with itself
    game.snake = Snake((100, 100), 20)
    game.snake.change_direction((1, 0))  # Move right
    game.snake.move()  # Move to create self collision
    game.snake.change_direction((0, 1))  # Move down
    game.snake.move()  # Move to create self collision
    game.snake.change_direction((-1, 0))  # Move left
    game.snake.move()  # Move to create self collision
    
    # Update game state to trigger collision check
    game.update()
    
    # Game should be over due to self collision
    assert game.game_over is True


def test_runtime_wiring():
    """Test that the runtime entry point can be called without errors."""
    # Mock pygame initialization to avoid actual display creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.quit') as mock_quit:
        
        # Mock the display surface
        mock_display.return_value = MagicMock()
        
        # Create a game instance to test initialization
        game = Game()
        
        # Verify initialization worked
        assert game is not None
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
        
        # Test that we can call the required methods without exceptions
        try:
            # Call update method
            game.update()
            
            # Call render method (mocked display)
            game.render()
            
            # Call restart method
            game.restart_game()
            
        except Exception as e:
            # If any exception occurs, fail the test
            pytest.fail(f"Runtime wiring test failed with exception: {e}")
        
        # Verify pygame was initialized and quit
        mock_init.assert_called_once()
        mock_quit.assert_called_once()