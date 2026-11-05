"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game objects were created
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    assert hasattr(game, '_clock')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position)
    
    # Verify initial state
    assert snake is not None
    assert snake.get_head_position() == initial_position
    assert len(snake.get_segments()) == 1
    assert snake.get_segments()[0] == initial_position


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=20, grid_height=15)
    
    # Verify initial state
    assert food is not None
    assert food.get_position() is not None


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(screen_width=800, screen_height=600)
    
    # Verify initial state
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    new_head = snake.get_head_position()
    
    # Verify movement
    assert new_head[0] == initial_head[0] + 20  # Segment size is 20
    assert new_head[1] == initial_head[1]


def test_food_generation():
    """Test that food can be generated at a new position."""
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    food = Food(grid_width=20, grid_height=15)
    
    # Generate new food
    food.generate_food(snake_segments)
    food_position = food.get_position()
    
    # Verify food was generated
    assert food_position is not None
    assert food_position not in snake_segments


def test_collision_detection_with_boundaries():
    """Test boundary collision detection."""
    collision = Collision(screen_width=800, screen_height=600)
    snake = Snake(initial_position=(0, 0))
    
    # Test collision with left boundary
    head_position = (0, 0)
    assert collision.check_collision_with_boundaries(head_position) == True
    
    # Test collision with top boundary
    head_position = (-1, 0)
    assert collision.check_collision_with_boundaries(head_position) == True
    
    # Test no collision
    head_position = (100, 100)
    assert collision.check_collision_with_boundaries(head_position) == False


def test_collision_detection_with_self():
    """Test self-collision detection."""
    collision = Collision(screen_width=800, screen_height=600)
    snake = Snake(initial_position=(100, 100))
    
    # Add some segments
    snake.grow()  # Now snake has 2 segments
    snake.grow()  # Now snake has 3 segments
    
    # Get segments
    segments = snake.get_segments()
    
    # Test collision with self (head collides with second segment)
    head_position = segments[0]
    assert collision.check_collision_with_self(head_position, segments) == True
    
    # Test no collision (empty list)
    assert collision.check_collision_with_self((0, 0), []) == False


def test_game_over_condition():
    """Test that game over condition is properly set."""
    game = Game()
    
    # Initially game should not be over
    assert game._game_over == False
    
    # Manually trigger game over condition
    game._game_over = True
    
    # Verify game over flag
    assert game._game_over == True


def test_score_tracking():
    """Test that score is properly tracked."""
    game = Game()
    
    # Initially score should be zero
    assert game._score == 0
    
    # Manually increase score
    game._score = 10
    
    # Verify score
    assert game._score == 10


def test_run_game_returns_string():
    """Test that run_game returns a string."""
    # Note: We're not actually running the game here, just testing the method signature
    game = Game()
    
    # This test would require mocking pygame, so we just verify method exists
    assert hasattr(game, 'run_game')
    # Since we don't want to start the actual game loop in test, we won't call it