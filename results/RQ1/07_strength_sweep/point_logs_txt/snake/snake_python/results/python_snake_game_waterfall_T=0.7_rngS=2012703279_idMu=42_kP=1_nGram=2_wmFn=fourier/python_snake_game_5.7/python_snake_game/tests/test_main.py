"""
Automated test suite for the Snake Game protocol and core rules.

This module contains tests for the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main modules can be imported and instantiated
    without issues, verifying the basic runtime setup.
    """
    # Test that we can import and instantiate the main components
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    assert game is not None
    assert isinstance(game, Game)
    
    snake = Snake()
    assert snake is not None
    assert isinstance(snake, Snake)
    
    food = Food(800, 600)
    assert food is not None
    assert isinstance(food, Food)
    
    # Test that collision class can be instantiated (it's static, so no args needed)
    collision = Collision
    assert collision is not None


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test focuses on the snake's ability to move in different directions
    and change direction appropriately.
    """
    # Create a snake at the origin
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Check initial state
    assert len(snake.get_body()) == 3
    assert snake.get_head() == (100, 100)
    assert snake.direction == "RIGHT"
    
    # Move the snake
    snake.move()
    assert snake.get_head() == (120, 100)  # Should have moved right
    
    # Change direction and move again
    snake.change_direction("UP")
    snake.move()
    assert snake.get_head() == (120, 80)  # Should have moved up
    
    # Change direction to opposite (should not change direction)
    snake.change_direction("DOWN")
    assert snake.direction == "UP"  # Should remain unchanged due to prevention of 180 turn
    
    # Change direction to valid direction
    snake.change_direction("LEFT")
    assert snake.direction == "LEFT"
    snake.move()
    assert snake.get_head() == (100, 80)  # Should have moved left


def test_food_generation():
    """
    Test food generation and consumption.
    
    This test verifies that food can be generated at random positions
    and properly marked as consumed.
    """
    food = Food(800, 600, 20)
    
    # Initially food should be marked as eaten
    assert food.is_consumed() == True
    
    # Generate food
    food.generate_food()
    
    # After generation, food should not be eaten
    assert food.is_consumed() == False
    assert food.get_position() is not None
    
    # Consume the food
    food.consume()
    
    # After consumption, food should be eaten
    assert food.is_consumed() == True


def test_collision_detection():
    """
    Test core collision detection logic.
    
    This test focuses on the fundamental collision rules:
    - Snake-food collision
    - Snake-boundary collision
    - Snake-self collision
    """
    # Test snake-food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert Collision.check_snake_food_collision(snake_head, food_position) == True
    
    food_position = (120, 100)
    assert Collision.check_snake_food_collision(snake_head, food_position) == False
    
    # Test boundary collision (snake head at boundary)
    screen_width, screen_height, segment_size = 800, 600, 20
    snake_head = (0, 100)  # At left boundary
    assert Collision.check_snake_boundary_collision(snake_head, screen_width, screen_height, segment_size) == True
    
    snake_head = (799, 100)  # Just inside right boundary
    assert Collision.check_snake_boundary_collision(snake_head, screen_width, screen_height, segment_size) == False
    
    # Test self collision (simple case)
    segments = [(100, 100), (120, 100), (140, 100), (160, 100)]
    assert Collision.check_snake_self_collision(segments) == False
    
    # Self collision when head touches body
    segments = [(100, 100), (120, 100), (100, 100)]  # Head hits body
    assert Collision.check_snake_self_collision(segments) == True


def test_game_initialization():
    """
    Test that game initializes properly with correct default values.
    """
    game = Game()
    
    # Check default screen dimensions
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    
    # Check that game components were initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.running == True
    assert game.score == 0
    assert game.game_over == False


def test_game_state_updates():
    """
    Test that game state updates correctly during gameplay.
    """
    # Mock the pygame modules to avoid needing display
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.time.Clock'):
        game = Game()
        
        # Set up a simple scenario for testing
        # Make snake head at food position
        game.snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=1)
        game.food = Food(800, 600, 20)
        game.food.position = (100, 100)
        game.food.is_eaten = False
        
        # Check that initial state matches expectations
        assert game.snake.get_head() == (100, 100)
        assert not game.game_over
        assert game.score == 0
        
        # Call update game state (this will trigger the collision check)
        game._update_game_state()
        
        # Score should increase because snake ate food
        assert game.score == 1
        
        # Food should now be marked as consumed
        assert game.food.is_consumed() == True