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
    """
    Test that the Game class can be initialized without errors.
    
    This test verifies that the game can be instantiated with default parameters
    and that all required components are properly set up.
    """
    # Initialize the game with default parameters
    game = Game()
    
    # Verify that game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state defaults
    assert game.game_over is False
    assert game.score == 0
    assert game.speed == 10
    
    # Verify that pygame was initialized
    assert pygame.get_init() is True


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test checks that the snake can move in different directions
    and that its position updates correctly.
    """
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position, segment_size=20)
    
    # Verify initial position
    assert snake.get_head_position() == initial_position
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify new position (should be 20 pixels to the right)
    expected_position = (120, 100)
    assert snake.get_head_position() == expected_position
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify new position (should be 20 pixels down)
    expected_position = (120, 120)
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """
    Test that food can be generated at random positions.
    
    This test ensures that the food generation mechanism works correctly
    and produces valid positions within the grid.
    """
    # Create food with a small grid for easier testing
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Generate food multiple times and verify positions
    for _ in range(10):
        old_position = food.get_position()
        food.generate_food()
        new_position = food.get_position()
        
        # Verify that a new position was generated
        assert old_position != new_position
        
        # Verify that position is within valid bounds
        x, y = new_position
        assert 0 <= x < 200  # 10 segments * 20 pixels
        assert 0 <= y < 200  # 10 segments * 20 pixels


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that collision detection works for food and boundaries.
    """
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    collision = Collision(grid_width=10, grid_height=10, segment_size=20)
    
    # Test food collision - place snake at food position
    food.position = (100, 100)  # Same position as snake head
    assert collision.check_food_collision(snake, food) is True
    
    # Test no food collision - place snake elsewhere
    snake.segments[0] = (50, 50)
    assert collision.check_food_collision(snake, food) is False
    
    # Test boundary collision - snake head outside grid
    snake.segments[0] = (-10, 100)  # Head outside left boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Test no boundary collision - snake head inside grid
    snake.segments[0] = (100, 100)
    assert collision.check_boundary_collision(snake) is False


def test_game_over_conditions():
    """
    Test that game over conditions are properly detected.
    
    This test ensures that the game properly detects when collisions occur
    and sets the game_over flag accordingly.
    """
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    collision = Collision(grid_width=10, grid_height=10, segment_size=20)
    
    # Test boundary collision triggers game over
    snake.segments[0] = (-10, 100)  # Head outside left boundary
    assert collision.check_collision(snake, food) is True
    
    # Reset snake and test self collision
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Self collision
    assert collision.check_self_collision(snake) is True
    assert collision.check_collision(snake, food) is True