"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This ensures the basic runtime wiring is functional and the
    core modules can be imported and used together.
    """
    # Test that we can create a game instance
    game = Game()
    
    # Test that game components are properly initialized
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')


def test_snake_movement_and_growth() -> None:
    """
    Test core snake behavior: movement and growth when eating food.
    
    This validates one small core rule of the game mechanics.
    """
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.get_length() == 1
    assert snake.get_head_position() == (100, 100)
    
    # Move the snake
    snake.move()
    assert snake.get_length() == 1  # Length doesn't change with move
    assert snake.get_head_position() == (120, 100)  # Moved right by segment size
    
    # Grow the snake
    snake.grow()
    assert snake.get_length() == 2
    assert snake.get_head_position() == (120, 100)
    
    # Move again
    snake.move()
    assert snake.get_length() == 2
    assert snake.get_head_position() == (140, 100)  # Moved right again


def test_food_generation() -> None:
    """
    Test that food can be generated at valid positions.
    """
    # Create food instance
    food = Food(grid_size=(20, 20), segment_size=20)
    
    # Generate food multiple times to verify randomness
    positions = set()
    for _ in range(100):
        food.generate_food()
        pos = food.get_position()
        positions.add(pos)
        # Verify position is within grid bounds
        assert 0 <= pos[0] < 400  # 20 * 20 grid
        assert 0 <= pos[1] < 400  # 20 * 20 grid
    
    # Should have generated multiple distinct positions
    assert len(positions) > 1


def test_collision_detection() -> None:
    """
    Test core collision detection functionality.
    """
    # Create collision detector
    collision = Collision(grid_size=(20, 20), segment_size=20)
    
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position) == True
    
    food_position = (120, 100)
    assert collision.check_food_collision(snake_head, food_position) == False
    
    # Test boundary collision
    inside_position = (100, 100)
    outside_position = (400, 100)  # Beyond grid
    assert collision.check_boundary_collision(inside_position) == False
    assert collision.check_boundary_collision(outside_position) == True
    
    # Test self collision
    segments = [(100, 100), (80, 100), (60, 100)]  # No collision
    assert collision.check_self_collision(segments) == False
    
    segments = [(100, 100), (80, 100), (100, 100)]  # Self collision
    assert collision.check_self_collision(segments) == True


def test_game_initialization() -> None:
    """
    Test that game initializes correctly with proper component setup.
    """
    # Create a game instance
    game = Game(screen_size=(400, 400))
    
    # Verify that components were created properly
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify grid size calculation
    expected_grid_size = (20, 20)  # 400 / 20 = 20
    assert game._grid_size == expected_grid_size
    assert game._segment_size == 20
    
    # Verify game state
    assert game._running is True
    assert game._score == 0