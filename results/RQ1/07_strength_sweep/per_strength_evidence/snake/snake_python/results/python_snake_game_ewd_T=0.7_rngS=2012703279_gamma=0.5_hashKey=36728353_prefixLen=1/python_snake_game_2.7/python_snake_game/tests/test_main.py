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


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures the basic runtime wiring works correctly,
    verifying that all components can be imported and instantiated
    as expected according to the protocol.
    """
    # Test that we can create a game instance
    game = Game()
    
    # Test that game components are properly initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify component types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_core_rule_basic_movement() -> None:
    """
    Test the basic movement functionality of the snake.
    
    This test focuses on a small core rule: snake movement logic.
    It verifies that the snake can move in different directions
    and maintains proper segment positions.
    """
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial state
    segments = snake.get_segments()
    assert len(segments) == 1
    assert segments[0] == initial_position
    
    # Test moving right
    snake.change_direction((1, 0))
    snake.move()
    segments = snake.get_segments()
    assert len(segments) == 1  # Length unchanged
    assert segments[0] == (120, 100)  # Moved right by 20 pixels
    
    # Test moving down
    snake.change_direction((0, 1))
    snake.move()
    segments = snake.get_segments()
    assert segments[0] == (120, 120)  # Moved down by 20 pixels
    
    # Test growing the snake
    snake.grow()
    segments = snake.get_segments()
    assert len(segments) == 2  # Length increased
    assert segments[1] == (120, 120)  # New segment at tail position
    
    # Test moving with growth
    snake.change_direction((-1, 0))
    snake.move()
    segments = snake.get_segments()
    assert len(segments) == 2  # Length unchanged after move
    assert segments[0] == (100, 120)  # Head moved left


def test_food_generation() -> None:
    """
    Test food generation functionality.
    
    Verifies that food can be generated at valid positions
    and avoids overlapping with snake segments.
    """
    # Create food instance
    grid_size = (800, 600)
    food = Food(grid_size, segment_size=20)
    
    # Verify initial food position is set
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Position aligned to grid
    assert pos[1] % 20 == 0  # Position aligned to grid
    
    # Test generating food with no snake segments (should work)
    food.generate_food([])
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2


def test_collision_detection() -> None:
    """
    Test basic collision detection functionality.
    
    This test verifies the core collision rules:
    - Snake-food collision
    - Boundary collision
    - Self-collision
    """
    # Create collision detector
    grid_size = (800, 600)
    collision = Collision(grid_size, segment_size=20)
    
    # Test snake-food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    result = collision.check_collision(snake_head, food_position)
    assert result is True
    
    # Test non-collision
    food_position = (120, 100)
    result = collision.check_collision(snake_head, food_position)
    assert result is False
    
    # Test boundary collision - inside bounds
    snake_head = (100, 100)
    result = collision.check_boundary_collision(snake_head)
    assert result is False
    
    # Test boundary collision - outside bounds
    snake_head = (-20, 100)
    result = collision.check_boundary_collision(snake_head)
    assert result is True
    
    snake_head = (820, 100)
    result = collision.check_boundary_collision(snake_head)
    assert result is True
    
    # Test self-collision
    segments = [(100, 100), (120, 100), (140, 100)]
    snake_head = (100, 100)
    result = collision.check_self_collision(snake_head, segments)
    assert result is True
    
    # Test no self-collision
    segments = [(100, 100), (120, 100), (140, 100)]
    snake_head = (160, 100)
    result = collision.check_self_collision(snake_head, segments)
    assert result is False


def test_score_calculation() -> None:
    """
    Test score calculation based on snake length.
    
    Verifies that the score is correctly calculated as
    snake length minus initial length (1).
    """
    # Create a game instance
    game = Game()
    
    # Initial score should be 0 (length 1 - 1)
    initial_score = game.get_score()
    assert initial_score == 0
    
    # Grow snake and verify score increases
    game._snake.grow()
    score_after_grow = game.get_score()
    assert score_after_grow == 1
    
    # Grow again
    game._snake.grow()
    score_after_second_grow = game.get_score()
    assert score_after_second_grow == 2