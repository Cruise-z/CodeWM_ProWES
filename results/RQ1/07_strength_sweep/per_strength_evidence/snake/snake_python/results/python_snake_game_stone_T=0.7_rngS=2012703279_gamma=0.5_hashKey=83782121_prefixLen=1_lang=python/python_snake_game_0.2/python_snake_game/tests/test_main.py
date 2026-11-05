"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game attributes are set correctly
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._score == 0
    assert game._game_over is False
    
    # Verify game objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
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
    assert snake.head == (120, 100)  # Moving right by segment size
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Down
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 120)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake and food instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    
    # Generate food
    food.generate_food((800, 600), snake.segments)
    
    # Verify food was generated
    assert food.is_generated() is True
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game objects
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    collision = Collision()
    
    # Generate food
    food.generate_food((800, 600), snake.segments)
    
    # Test snake-food collision (should be false initially)
    assert collision.check_snake_food_collision(snake, food) is False
    
    # Move snake to food position
    snake._segments = [(200, 200)]  # Directly modify for testing
    food._position = (200, 200)
    
    # Test collision after positioning
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Test boundary collision (should be false initially)
    assert collision.check_snake_boundary_collision(snake, (800, 600)) is False
    
    # Test self collision (should be false initially)
    assert collision.check_snake_self_collision(snake) is False
    
    # Clean up
    pygame.quit()


def test_game_loop_wiring():
    """Test basic game loop wiring without actual rendering."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game objects are properly wired
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Verify snake and food are connected properly
    assert game._snake._segment_size == game._segment_size
    assert game._food._segment_size == game._segment_size
    
    # Clean up
    pygame.quit()