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
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.score == 0
    assert game.game_over == False
    assert game.running == False
    
    # Verify snake and food are initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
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
    assert snake.head == (120, 100)  # Moved right by segment_size
    
    # Change direction and move
    snake.change_direction((0, 1))  # Down
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 120)  # Moved down
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=(10, 10), segment_size=20)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate food at a position that doesn't collide with snake
    snake_segments = [(0, 0), (20, 0)]
    food.generate_food(snake_segments)
    
    # Verify position is valid (not overlapping with snake)
    assert food.position not in snake_segments
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Test snake-food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    result = Collision.check_snake_food_collision(snake_head, food_position)
    assert result == True
    
    # Test boundary collision (out of bounds)
    head_position = (-10, 100)
    boundaries = (800, 600)
    result = Collision.check_boundary_collision(head_position, boundaries)
    assert result == True
    
    # Test self collision (snake overlapping with itself)
    snake_segments = [(100, 100), (120, 100), (100, 100)]  # Head overlaps with tail
    result = Collision.check_self_collision(snake_segments)
    assert result == True
    
    # Test no collision case
    snake_segments = [(100, 100), (120, 100), (140, 100)]
    result = Collision.check_self_collision(snake_segments)
    assert result == False
    
    # Clean up
    pygame.quit()


def test_game_over_conditions():
    """Test game over conditions."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test boundary collision triggers game over
    # Set snake to hit boundary
    game.snake = Snake(initial_position=(-20, 100), segment_size=20)
    
    # Update game state to trigger collision check
    game.update_game_state()
    
    # Verify game over flag is set
    assert game.game_over == True
    
    # Test restart functionality
    game.restart_game()
    
    # Verify game state reset
    assert game.game_over == False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Clean up
    pygame.quit()