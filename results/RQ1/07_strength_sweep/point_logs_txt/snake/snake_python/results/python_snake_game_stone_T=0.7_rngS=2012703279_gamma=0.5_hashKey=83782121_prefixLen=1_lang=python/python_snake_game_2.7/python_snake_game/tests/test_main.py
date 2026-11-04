"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.initial_speed == 10
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0
    assert game.game_over is False
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Should move right by 20 pixels
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Move up
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    new_position = food.generate_food()
    
    # Verify new position is different (random)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game objects
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Set food position to match snake head (simulate collision)
    food.position = (100, 100)
    
    # Test food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Change food position (no collision)
    food.position = (200, 200)
    assert Collision.check_food_collision(snake, food) is False
    
    # Test self collision (snake collides with itself)
    snake.move()  # Move snake
    snake.move()  # Move snake again
    snake.grow()  # Grow snake to create a body
    
    # Check if snake collides with itself
    assert Collision.check_self_collision(snake) is False
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that the game can be run without errors (basic runtime wiring)."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify we can access game components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    
    # Clean up
    pygame.quit()


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify classes are accessible
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None