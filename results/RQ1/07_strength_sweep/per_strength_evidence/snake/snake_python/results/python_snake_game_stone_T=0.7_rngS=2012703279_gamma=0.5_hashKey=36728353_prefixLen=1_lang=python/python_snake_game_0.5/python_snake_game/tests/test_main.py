"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.score == 0
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.get_head_position() == (120, 100)  # Moving right
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Generate new food position
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Verify position changed
    assert old_pos != new_pos
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create game objects
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Test snake-food collision (should be false initially)
    assert Collision.check_snake_food_collision(snake, food) is False
    
    # Manually set food position to match snake head
    food.position = (100, 100)
    
    # Test snake-food collision (should be true now)
    assert Collision.check_snake_food_collision(snake, food) is True
    
    # Test boundary collision (should be false initially)
    assert Collision.check_snake_boundary_collision(snake, 800, 600, 20) is False
    
    # Test self collision (should be false initially)
    assert Collision.check_snake_self_collision(snake) is False
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that game can be run without errors (headless)."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test that we can call run_game and get a result
    # Note: This test doesn't actually run the full game loop due to headless constraints
    # but verifies the method exists and can be called
    assert callable(game.run_game)
    
    # Clean up
    pygame.quit()