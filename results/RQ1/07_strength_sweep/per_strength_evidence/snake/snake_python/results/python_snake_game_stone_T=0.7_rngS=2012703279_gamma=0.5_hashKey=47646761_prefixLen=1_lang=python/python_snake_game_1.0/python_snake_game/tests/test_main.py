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
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == 10
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.length == 1
    assert snake.head == (100, 100)
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moving right by segment size (20)
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food(grid_width=40, grid_height=30)
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (or could be the same, but we're just checking it generates)
    assert food.position is not None
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create collision detector
    collision = Collision(grid_width=40, grid_height=30)
    
    # Test wall collision - inside bounds
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((1000, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 1000))
    
    # Test self collision with empty segments list (should not crash)
    assert not collision.check_self_collision((100, 100), [])
    
    # Clean up
    pygame.quit()


def test_game_loop_integration():
    """Test integration of core game components."""
    # Initialize Pygame
    pygame.init()
    
    # Create game instance
    game = Game(screen_width=800, screen_height=600, 
                grid_width=40, grid_height=30, segment_size=20)
    
    # Verify game components are correctly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify snake initial position is correct
    expected_initial_x = 40 // 2 * 20  # 400
    expected_initial_y = 30 // 2 * 20  # 300
    assert game.snake.head == (expected_initial_x, expected_initial_y)
    
    # Verify food position is set
    assert game.food.position is not None
    
    # Verify collision detector is configured correctly
    assert game.collision.grid_width == 40
    assert game.collision.grid_height == 30
    assert game.collision.segment_size == 20
    
    # Clean up
    pygame.quit()