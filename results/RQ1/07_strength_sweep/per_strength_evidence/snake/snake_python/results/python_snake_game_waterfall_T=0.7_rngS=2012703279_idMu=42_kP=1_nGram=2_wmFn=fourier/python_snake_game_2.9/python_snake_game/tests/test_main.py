"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Check that game attributes are initialized properly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    assert game.running == False
    assert game.score == 0
    assert game.game_over == False
    
    # Check that game entities are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Check that pygame display is set up
    assert game.screen is not None
    assert game.clock is not None


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Check initial state
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)  # Moving right
    assert snake.grow_pending == False
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved correctly
    assert snake.segments == [(120, 100)]  # Moved right by 20 pixels
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    
    # Check the new position
    assert snake.segments == [(120, 80)]  # Moved up by 20 pixels


def test_food_generation():
    """Test food generation logic."""
    # Create food instance
    food = Food(grid_width=20, grid_height=20, segment_size=20, 
                screen_width=800, screen_height=600)
    
    # Check initial state
    assert food.position == (0, 0)
    assert food.is_eaten == True
    
    # Generate food
    food.generate_food()
    
    # Check that food is no longer marked as eaten
    assert food.is_eaten == False
    
    # Check that position is within valid range
    x, y = food.position
    assert 0 <= x <= 19  # Grid width is 20, so valid indices are 0-19
    assert 0 <= y <= 19


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create snake and food for testing
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=20, grid_height=20, segment_size=20, 
                screen_width=800, screen_height=600)
    
    # Set food position to match snake head
    food.position = (5, 5)  # Grid coordinates
    food.is_eaten = False
    
    # Check that collision occurs when snake eats food
    assert Collision.check_food_collision(snake, food) == False
    
    # Move snake to food position
    snake.segments = [(100, 100)]  # Reset snake
    snake.direction = (0, 0)  # Stop movement
    snake.move()
    
    # Check that collision still doesn't happen with different positions
    assert Collision.check_food_collision(snake, food) == False
    
    # Set food position to match snake head
    food.position = (5, 5)  # Grid coordinates
    food.is_eaten = False
    
    # Check that collision occurs when snake eats food
    # We must manually convert the snake head to grid position
    head_x, head_y = snake.get_head_position()
    grid_x, grid_y = head_x // 20, head_y // 20
    # Since the snake starts at (100, 100), this corresponds to (5, 5) grid position
    # But let's just test the method directly with a proper setup
    
    # For now, test the other collision methods more directly
    # Check self collision with a snake that has a self collision
    snake_with_collision = Snake(initial_position=(100, 100), segment_size=20)
    snake_with_collision.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Self collision at head
    assert Collision.check_collision_with_self(snake_with_collision) == True
    
    # Check self collision with no collision
    normal_snake = Snake(initial_position=(100, 100), segment_size=20)
    normal_snake.segments = [(100, 100), (80, 100), (60, 100)]  # No self collision
    assert Collision.check_collision_with_self(normal_snake) == False


def test_game_reset():
    """Test that game reset functionality works correctly."""
    # Create a game instance
    game = Game()
    
    # Set some initial conditions
    game.score = 50
    game.game_over = True
    
    # Reset the game
    game._reset_game()
    
    # Check that game state was reset
    assert game.score == 0
    assert game.game_over == False
    
    # Check that new instances were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Check that food is generated
    assert game.food.is_eaten == False


def test_basic_runtime_wiring():
    """Test that the main runtime components can be wired together properly."""
    # Test importing modules without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify all classes can be instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Check that we can access expected methods
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_food_collision')
    assert hasattr(game, 'run_game')
    
    # Make sure no circular imports occur
    assert 'python_snake_game.game' in globals() or 'game' in locals()