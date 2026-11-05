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
    # Given
    screen_size = (800, 600)
    initial_snake_position = (100, 100)
    segment_size = 20
    
    # When
    game = Game(
        screen_size=screen_size,
        initial_snake_position=initial_snake_position,
        segment_size=segment_size
    )
    
    # Then
    assert game.screen_size == screen_size
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When
    original_head = snake.head
    snake.move()
    
    # Then
    expected_head = (original_head[0] + segment_size, original_head[1])
    assert snake.head == expected_head


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    food = Food(
        grid_size=(screen_size[0] // segment_size, screen_size[1] // segment_size),
        segment_size=segment_size
    )
    
    # When
    original_position = food.position
    food._generate_food()
    
    # Then
    assert food.position != original_position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with food
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # When
    result = collision.check_collision(snake_head, food_position)
    
    # Then
    assert result is True
    
    # Test no collision with food
    food_position = (120, 100)
    
    # When
    result = collision.check_collision(snake_head, food_position)
    
    # Then
    assert result is False


def test_wall_collision():
    """Test wall collision detection."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with left wall
    snake_head = (-10, 100)
    
    # When
    result = collision.check_wall_collision(snake_head)
    
    # Then
    assert result is True
    
    # Test no collision with wall
    snake_head = (100, 100)
    
    # When
    result = collision.check_wall_collision(snake_head)
    
    # Then
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with self (head at same position as body segment)
    snake_head = (100, 100)
    snake_segments = [(100, 100), (80, 100)]  # Head overlaps with first body segment
    
    # When
    result = collision.check_self_collision(snake_head, snake_segments)
    
    # Then
    assert result is True
    
    # Test no collision with self
    snake_head = (120, 100)
    snake_segments = [(100, 100), (80, 100)]
    
    # When
    result = collision.check_self_collision(snake_head, snake_segments)
    
    # Then
    assert result is False


def test_game_wiring():
    """Test that the main components work together correctly."""
    # Given
    game = Game()
    
    # When
    # Verify that the game has all required components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    
    # Verify that the game entities are of correct types
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify that the game can be run (no errors in initialization)
    # This test doesn't actually run the game loop but ensures initialization
    # doesn't throw exceptions
    try:
        # These should not raise exceptions
        snake_head = game.snake.head
        food_pos = game.food.position
        screen_size = game.screen_size
        
        # Test basic operations
        game.snake.move()
        game.snake.change_direction((0, -1))
        
        # Test collision checks
        collision_result = game.collision.check_collision(snake_head, food_pos)
        wall_collision = game.collision.check_wall_collision(snake_head)
        self_collision = game.collision.check_self_collision(snake_head, game.snake.segments)
        
        # All assertions pass if we reach here without exceptions
        assert True  # If we got here, initialization and basic operations succeeded
        
    except Exception as e:
        # If any exception occurs, fail the test
        raise AssertionError(f"Game wiring failed: {str(e)}")


def test_snake_growth():
    """Test that snake grows when eating food."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # When
    snake.grow()
    
    # Then
    assert len(snake.segments) == initial_length + 1


def test_snake_direction_change():
    """Test that snake can change direction safely."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Store initial direction
    initial_direction = snake.direction
    
    # When
    snake.change_direction((0, -1))  # Change to up
    
    # Then
    assert snake.direction != initial_direction
    assert snake.direction == (0, -1)


def test_snake_no_180_turn():
    """Test that snake cannot make a 180-degree turn."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Store initial direction
    initial_direction = snake.direction
    
    # Try to reverse direction (should not change)
    snake.change_direction((initial_direction[0] * -1, initial_direction[1] * -1))
    
    # Then
    assert snake.direction == initial_direction


def test_food_reset():
    """Test that food can be reset to a new position."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    food = Food(
        grid_size=(screen_size[0] // segment_size, screen_size[1] // segment_size),
        segment_size=segment_size
    )
    
    original_position = food.position
    
    # When
    food.reset()
    
    # Then
    assert food.position != original_position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_snake_reset():
    """Test that snake can be reset to initial state."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Grow the snake
    snake.grow()
    initial_length = len(snake.segments)
    
    # Change direction
    snake.change_direction((0, -1))
    initial_direction = snake.direction
    
    # When
    snake.reset()
    
    # Then
    assert len(snake.segments) == 1
    assert snake.head == initial_position
    assert snake.direction == (1, 0)  # Default direction is right