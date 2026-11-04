"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    
    # Clean up pygame
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    
    # Move the snake
    snake.move()
    
    # Verify the snake moved correctly (should move right by default)
    assert snake.head == (120, 100)
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Down
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 120)
    
    pygame.quit()


def test_food_generation():
    """Test that food can be generated at random positions."""
    pygame.init()
    
    # Create food instance
    food = Food(grid_size=(20, 15), segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Position should have changed
    assert food.get_position() != original_position
    
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    pygame.init()
    
    # Create collision detector
    collision = Collision(grid_size=(20, 15), segment_size=20)
    
    # Test food collision
    head_pos = (40, 40)
    food_pos = (40, 40)
    
    result = collision.check_food_collision(head_pos, food_pos)
    assert result is True
    
    # Test wall collision - inside bounds
    head_pos = (40, 40)
    boundaries = (800, 600)
    
    result = collision.check_wall_collision(head_pos, boundaries)
    assert result is False
    
    # Test wall collision - outside bounds
    head_pos = (-10, 40)
    
    result = collision.check_wall_collision(head_pos, boundaries)
    assert result is True
    
    # Test self collision - no collision
    head_pos = (40, 40)
    segments = [(40, 40), (20, 40), (0, 40)]
    
    result = collision.check_self_collision(head_pos, segments)
    assert result is False
    
    # Test self collision - with collision
    head_pos = (40, 40)
    segments = [(60, 40), (40, 40), (20, 40)]
    
    result = collision.check_self_collision(head_pos, segments)
    assert result is True
    
    pygame.quit()


def test_game_loop_integration():
    """Test that the game components work together in a basic scenario."""
    pygame.init()
    
    # Create game instance
    game = Game(screen_width=400, screen_height=300, grid_size=(10, 8), segment_size=40)
    
    # Verify initial state
    assert game.snake.head == (200, 150)  # Center of screen
    assert game.score == 0
    assert game.game_over is False
    
    # Simulate a simple food collection
    # Set food position to snake head position to simulate eating
    game.food.position = game.snake.head
    
    # Update game state (this would normally happen in the main loop)
    game.update()
    
    # Score should increase and snake should grow
    assert game.score == 10
    assert game.snake.length == 2
    
    pygame.quit()