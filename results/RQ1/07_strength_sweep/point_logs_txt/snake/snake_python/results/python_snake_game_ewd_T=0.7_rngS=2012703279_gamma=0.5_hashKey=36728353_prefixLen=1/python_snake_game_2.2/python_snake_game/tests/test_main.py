"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the runtime entry point can be imported and instantiated.
    
    This ensures the basic module structure and imports work correctly.
    """
    # Test that we can create a Game instance without errors
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_paused')


def test_core_rule_snake_movement() -> None:
    """
    Test the core rule: snake moves in the correct direction.
    
    This validates the fundamental behavior of snake movement.
    """
    # Create a snake at a known position
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.get_head() == initial_position
    assert snake.get_body() == [initial_position]
    assert snake.get_direction() == (10, 0)  # Default direction is right
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_head = (15, 5)  # Moved 10 units right
    assert snake.get_head() == expected_head
    assert len(snake.get_body()) == 1  # Body length unchanged
    
    # Change direction and move again
    snake.change_direction((0, 10))  # Move down
    snake.move()
    
    # Verify new direction
    expected_head = (15, 15)  # Moved 10 units down
    assert snake.get_head() == expected_head
    assert snake.get_direction() == (0, 10)


def test_core_rule_food_generation() -> None:
    """
    Test the core rule: food can be generated at random positions.
    
    This validates the fundamental behavior of food generation.
    """
    # Create food with a known grid size
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Verify initial food position is set
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert 0 <= position[0] < grid_size[0]
    assert 0 <= position[1] < grid_size[1]
    
    # Generate new food and verify it's different
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Position might be the same (very low probability), but let's ensure it's valid
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_core_rule_collision_detection() -> None:
    """
    Test the core rule: collision detection works correctly.
    
    This validates the fundamental behavior of collision handling.
    """
    # Create test data
    snake_body = [(5, 5), (4, 5), (3, 5)]
    food_position = (10, 10)
    grid_size = (20, 20)
    
    # Test collision detection
    collision_result = Collision.check_collision(
        snake_body, food_position, grid_size
    )
    
    # Verify results
    assert isinstance(collision_result, dict)
    assert 'snake_food_collision' in collision_result
    assert 'snake_self_collision' in collision_result
    assert 'out_of_bounds_collision' in collision_result
    
    # No collisions in this case
    assert collision_result['snake_food_collision'] is False
    assert collision_result['snake_self_collision'] is False
    assert collision_result['out_of_bounds_collision'] is False
    
    # Test self collision case
    snake_body_with_self_collision = [(5, 5), (4, 5), (5, 5)]  # Head collides with body
    collision_result = Collision.check_collision(
        snake_body_with_self_collision, food_position, grid_size
    )
    
    assert collision_result['snake_self_collision'] is True
    
    # Test out of bounds case
    out_of_bounds_body = [(-1, 5), (0, 5), (1, 5)]
    collision_result = Collision.check_collision(
        out_of_bounds_body, food_position, grid_size
    )
    
    assert collision_result['out_of_bounds_collision'] is True


def test_game_initialization() -> None:
    """
    Test that the Game class initializes correctly.
    
    This ensures all components are properly initialized.
    """
    # Create a game instance
    game = Game()
    
    # Verify game attributes are set
    assert game.is_game_over() is False
    assert game.is_paused() is False
    assert game.get_score() == 0
    
    # Verify game entities exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify default values
    assert game._screen_size == (800, 600)
    assert game._grid_size == (40, 30)
    assert game._initial_speed == 10