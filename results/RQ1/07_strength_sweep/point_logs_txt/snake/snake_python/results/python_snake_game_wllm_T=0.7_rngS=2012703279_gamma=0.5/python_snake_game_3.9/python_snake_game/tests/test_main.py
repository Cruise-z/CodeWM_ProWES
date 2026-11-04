"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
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
    """Test that the Snake can move in different directions."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When - Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Then
    expected_head = (120, 100)  # Moved 20 pixels to the right
    assert snake.head == expected_head
    
    # When - Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Then
    expected_head = (120, 120)  # Moved 20 pixels down
    assert snake.head == expected_head


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    food = Food(
        grid_size=(screen_size[0] // segment_size, screen_size[1] // segment_size),
        segment_size=segment_size
    )
    
    # When
    # Generate food without any snake segments (should always succeed)
    food.generate_food([])
    
    # Then
    assert food.is_eaten() is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # When - Check wall collision (head outside screen)
    head_position = (-10, 100)  # Head outside left boundary
    
    # Then
    assert collision.check_wall_collision(head_position) is True
    
    # When - Check wall collision (head inside screen)
    head_position = (100, 100)  # Head inside screen
    
    # Then
    assert collision.check_wall_collision(head_position) is False


def test_game_reset():
    """Test that the Game can be reset to its initial state."""
    # Given
    game = Game()
    
    # Modify game state
    game.score = 10
    game.game_over = True
    game.snake.change_direction((0, 1))
    game.snake.move()
    
    # When
    game.reset()
    
    # Then
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.direction == (1, 0)  # Default direction
    assert game.snake.head == (100, 100)  # Default position


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # Store initial segments count
    initial_segments = len(snake.segments)
    
    # When
    snake.grow()
    
    # Then
    assert len(snake.segments) == initial_segments + 1
    # New segment should be at the tail position (which was the last segment before growth)
    tail_segment = snake.segments[-1]
    assert tail_segment == initial_position  # Since we only have one segment initially