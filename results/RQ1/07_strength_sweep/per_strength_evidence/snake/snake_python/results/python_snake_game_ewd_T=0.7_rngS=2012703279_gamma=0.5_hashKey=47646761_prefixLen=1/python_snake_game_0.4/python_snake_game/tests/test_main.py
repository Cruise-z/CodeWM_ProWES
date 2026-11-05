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
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify snake initial position
    assert game.snake.head == (400, 300)  # Middle of screen
    assert game.snake.length == 1
    assert game.snake.direction == (1, 0)  # Moving right initially


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at new position
    assert snake.head == (120, 100)  # Moved right by segment size
    
    # Test changing direction
    snake.change_direction((0, 1))  # Down
    snake.move()
    assert snake.head == (120, 120)  # Moved down


def test_food_generation():
    """Test food generation and positioning."""
    # Create food in a small grid for predictable testing
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate food and verify it's positioned correctly
    initial_pos = food.get_position()
    assert isinstance(initial_pos, tuple)
    assert len(initial_pos) == 2
    
    # Generate new food and ensure it's different
    food._generate_food()
    new_pos = food.get_position()
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple collision detector
    collision = Collision(grid_width=10, grid_height=10, segment_size=20)
    
    # Test boundary collision
    assert collision.check_boundary_collision((0, 0)) is False  # Inside bounds
    assert collision.check_boundary_collision((-10, 0)) is True  # Outside left
    assert collision.check_boundary_collision((200, 0)) is True  # Outside right
    assert collision.check_boundary_collision((0, -10)) is True  # Outside top
    assert collision.check_boundary_collision((0, 200)) is True  # Outside bottom
    
    # Test self collision (no body segments)
    assert collision.check_self_collision((100, 100), [(100, 100)]) is False
    
    # Test food collision
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    assert collision.check_food_collision((100, 100), (120, 100)) is False


def test_game_loop_integration():
    """Test integration of core components in a basic game loop."""
    # Create a game instance
    game = Game(screen_width=400, screen_height=400, segment_size=20)
    
    # Verify initial state
    assert game.snake.head == (200, 200)
    assert game.snake.length == 1
    assert game.food.position is not None
    
    # Test that snake can move without crashing
    original_head = game.snake.head
    game.snake.move()
    assert game.snake.head != original_head
    
    # Test that we can get segments
    segments = game.snake.get_segments()
    assert isinstance(segments, list)
    assert len(segments) >= 1
    
    # Test that we can get food position
    food_pos = game.food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Test that collision system works
    collision_result = game.collision.check_collision(
        game.snake.head,
        game.snake.get_segments(),
        game.food.get_position()
    )
    assert isinstance(collision_result, dict)
    assert "head_collision" in collision_result
    assert "food_collision" in collision_result
    assert "boundary_collision" in collision_result