"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between game components without relying on UI.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    game = Game(initial_snake_position=(100, 100))
    
    # Store initial position
    initial_head = game.snake.head
    
    # Move the snake
    game.snake.move()
    
    # Check that the head has moved in the correct direction
    expected_head = (initial_head[0] + 20, initial_head[1])  # Moving right
    assert game.snake.head == expected_head


def test_snake_growth():
    """Test that the snake grows when it eats food."""
    game = Game(initial_snake_position=(100, 100))
    
    # Store initial segments count
    initial_segments = len(game.snake.segments)
    
    # Grow the snake
    game.snake.grow()
    
    # Check that the snake has grown
    assert len(game.snake.segments) == initial_segments + 1


def test_food_generation():
    """Test that food is generated at valid positions."""
    game = Game()
    
    # Generate new food
    game.food.generate_food(game.snake.segments)
    
    # Check that food position is valid
    assert 0 <= game.food.position[0] < game.screen_width
    assert 0 <= game.food.position[1] < game.screen_height


def test_collision_detection():
    """Test collision detection between snake and food."""
    game = Game(initial_snake_position=(100, 100))
    
    # Position food at the same location as snake head
    game.food.position = game.snake.head
    
    # Check collision
    collision_result = Collision.check_collision(
        game.snake.head,
        game.food.position,
        game.segment_size
    )
    
    assert collision_result is True


def test_boundary_collision():
    """Test collision detection with game boundaries."""
    game = Game()
    
    # Test collision with left boundary
    head_position = (-10, 100)
    collision_result = Collision.check_boundary_collision(
        head_position,
        game.screen_width,
        game.screen_height,
        game.segment_size
    )
    assert collision_result is True
    
    # Test collision with top boundary
    head_position = (100, -10)
    collision_result = Collision.check_boundary_collision(
        head_position,
        game.screen_width,
        game.screen_height,
        game.segment_size
    )
    assert collision_result is True
    
    # Test no collision
    head_position = (100, 100)
    collision_result = Collision.check_boundary_collision(
        head_position,
        game.screen_width,
        game.screen_height,
        game.segment_size
    )
    assert collision_result is False


def test_self_collision():
    """Test collision detection with snake's own body."""
    game = Game(initial_snake_position=(100, 100))
    
    # Add a segment to create a potential self-collision
    game.snake.grow()
    
    # Move snake so head touches body
    game.snake.move()
    
    # Check self collision
    collision_result = Collision.check_self_collision(
        game.snake.segments,
        game.segment_size
    )
    
    assert collision_result is True


def test_game_update_with_food_collision():
    """Test game update when snake eats food."""
    game = Game(initial_snake_position=(100, 100))
    
    # Position food at snake head
    game.food.position = game.snake.head
    
    # Store initial state
    initial_score = game.score
    initial_segments = len(game.snake.segments)
    
    # Update game
    game.update()
    
    # Check that score increased and snake grew
    assert game.score == initial_score + 10
    assert len(game.snake.segments) == initial_segments + 1
    assert game.game_over is False


def test_game_update_with_boundary_collision():
    """Test game update when snake hits boundary."""
    game = Game(initial_snake_position=(0, 100))
    
    # Change direction to move left (into boundary)
    game.snake.change_direction((-1, 0))
    
    # Update game
    game.update()
    
    # Check that game is over
    assert game.game_over is True


def test_game_update_with_self_collision():
    """Test game update when snake collides with itself."""
    game = Game(initial_snake_position=(100, 100))
    
    # Create a situation where snake will collide with itself
    game.snake.grow()
    game.snake.change_direction((0, 1))
    game.snake.move()
    game.snake.change_direction((1, 0))
    game.snake.move()
    
    # Update game
    game.update()
    
    # Check that game is over
    assert game.game_over is True


def test_run_game_returns_correct_result():
    """Test that run_game returns correct result when game ends."""
    game = Game()
    
    # Mock pygame.quit to avoid actual quit
    with patch('pygame.quit'):
        # Mock the update method to immediately end game
        with patch.object(game, 'update', side_effect=Exception("Game Over")):
            with pytest.raises(Exception, match="Game Over"):
                game.run_game()