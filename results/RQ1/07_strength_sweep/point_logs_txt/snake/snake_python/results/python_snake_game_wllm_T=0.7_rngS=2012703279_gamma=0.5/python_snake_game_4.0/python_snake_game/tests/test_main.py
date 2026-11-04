"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game entities were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    
    # Verify screen setup
    assert game.screen is not None
    assert game.screen_size == (800, 600)
    
    # Clean up pygame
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
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moved 20 pixels to the right
    assert len(snake.segments) == 1  # Length unchanged
    
    # Change direction and move
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 80)  # Moved 20 pixels up
    
    # Clean up pygame
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=(20, 20), segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate food at a specific position
    food._generate_food()
    
    # Verify position is within expected range
    assert 0 <= food.position[0] < 400  # 20 * 20 = 400
    assert 0 <= food.position[1] < 400
    
    # Clean up pygame
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a collision detector
    collision = Collision(screen_size=(800, 600), segment_size=20)
    
    # Test food collision (should be true when positions match)
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test food collision (should be false when positions don't match)
    food_position = (120, 100)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test wall collision (inside bounds)
    snake_head = (100, 100)
    assert collision.check_wall_collision(snake_head) is False
    
    # Test wall collision (outside bounds)
    snake_head = (-10, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test self collision (no body segments yet)
    snake_segments = [(100, 100)]  # Just head
    assert collision.check_self_collision(snake_head, snake_segments) is False
    
    # Test self collision (head hits body)
    snake_segments = [(100, 100), (80, 100)]  # Head and one body segment
    assert collision.check_self_collision(snake_head, snake_segments) is True
    
    # Clean up pygame
    pygame.quit()


def test_game_over_conditions():
    """Test game over conditions through basic state checks."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test initial state
    assert game.game_over is False
    
    # Test that snake starts with one segment
    assert len(game.snake.segments) == 1
    
    # Test that snake moves correctly
    initial_head = game.snake.head
    game.snake.move()
    new_head = game.snake.head
    assert new_head != initial_head
    
    # Clean up pygame
    pygame.quit()