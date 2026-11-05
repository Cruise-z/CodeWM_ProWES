"""
Protocol-level test for the Snake game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime components can be imported and instantiated."""
    # Test that all modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated without errors
    game = Game()
    assert game is not None
    
    # Test that game components are properly initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen')


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Initialize components
    game = Game(800, 600, 40, 30, 20)
    
    # Get initial snake and food positions
    initial_snake_pos = game._snake.get_head_position()
    initial_food_pos = game._food.get_position()
    
    # Ensure they are initially different
    assert initial_snake_pos != initial_food_pos
    
    # Manually place food at snake head position to test collision
    game._food._position = initial_snake_pos
    game._food._is_eaten = False
    
    # Check collision detection
    collision_result = game._collision.check_collision(
        game._snake.get_head_position(),
        game._snake.get_all_segments(),
        game._food.get_position()
    )
    
    # Should detect food collision
    assert collision_result == 'food'
    
    # Now test boundary collision
    # Move snake outside boundary
    game._snake.reset((0, 0))  # Reset to top-left corner
    game._snake.change_direction((-1, 0))  # Move left to go out of bounds
    
    # Move the snake to test boundary collision
    game._snake.move()
    head_pos = game._snake.get_head_position()
    
    # Check boundary collision
    boundary_collision = game._collision._check_boundary_collision(head_pos)
    assert boundary_collision is True
    
    # Test self collision
    # Create a simple scenario where snake head touches its body
    game._snake.reset((100, 100))  # Reset to center
    game._snake.grow()  # Make snake longer
    game._snake.grow()  # Make snake even longer
    
    # Move snake so head touches second segment
    game._snake.change_direction((1, 0))  # Move right
    game._snake.move()  # Move once
    
    # Check self collision detection
    head_pos = game._snake.get_head_position()
    segments = game._snake.get_all_segments()
    self_collision = game._collision._check_self_collision(head_pos, segments)
    assert self_collision is True


def test_snake_movement_and_growth():
    """Test snake movement and growth logic."""
    # Initialize snake at center
    snake = Snake((200, 200), 20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move snake
    snake.move()
    new_head = snake.get_head_position()
    
    # Check that head moved correctly (right by default)
    expected_new_head = (initial_head[0] + 20, initial_head[1])
    assert new_head == expected_new_head
    
    # Check that snake grew when told to
    initial_length = len(snake.get_all_segments())
    snake.grow()
    final_length = len(snake.get_all_segments())
    
    assert final_length == initial_length + 1


def test_food_generation():
    """Test food generation logic."""
    food = Food(40, 30, 20)
    
    # Initially food should be marked as eaten
    assert food.is_eaten() is True
    
    # After generation, food should not be eaten
    food.generate_food([(0, 0)])
    assert food.is_eaten() is False
    
    # Check that generated food position is valid
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Multiple of segment size
    assert pos[1] % 20 == 0


def test_collision_boundaries():
    """Test boundary collision detection specifically."""
    collision_handler = Collision(800, 600, 20)
    
    # Test positions inside boundary
    inside_pos = (100, 100)
    assert collision_handler._check_boundary_collision(inside_pos) is False
    
    # Test positions outside boundary (left)
    outside_left = (-10, 100)
    assert collision_handler._check_boundary_collision(outside_left) is True
    
    # Test positions outside boundary (right)
    outside_right = (810, 100)
    assert collision_handler._check_boundary_collision(outside_right) is True
    
    # Test positions outside boundary (top)
    outside_top = (100, -10)
    assert collision_handler._check_boundary_collision(outside_top) is True
    
    # Test positions outside boundary (bottom)
    outside_bottom = (100, 610)
    assert collision_handler._check_boundary_collision(outside_bottom) is True


def test_game_over_scenarios():
    """Test various game over scenarios."""
    game = Game(800, 600, 40, 30, 20)
    
    # Test boundary collision game over
    game._snake.reset((0, 0))  # Start at origin
    game._snake.change_direction((-1, 0))  # Move left to go out of bounds
    game._update_game_state()  # This should set game_over=True
    
    assert game._game_over is True
    
    # Reset for next test
    game = Game(800, 600, 40, 30, 20)
    
    # Test self collision game over
    game._snake.reset((100, 100))  # Start at center
    game._snake.grow()  # Make snake longer
    game._snake.grow()  # Make snake even longer
    
    # Move snake so head touches second segment
    game._snake.change_direction((1, 0))  # Move right
    game._update_game_state()  # This should set game_over=True
    
    assert game._game_over is True