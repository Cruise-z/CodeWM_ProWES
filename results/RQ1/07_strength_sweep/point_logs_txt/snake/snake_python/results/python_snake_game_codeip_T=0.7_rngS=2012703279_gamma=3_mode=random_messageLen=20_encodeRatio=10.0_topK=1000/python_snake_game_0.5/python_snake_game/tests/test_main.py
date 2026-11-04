"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main game components without
relying on the graphical UI.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly with default parameters."""
    game = Game()
    
    assert game.score == 0
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over


def test_game_score_property():
    """Test that the score property returns the correct value."""
    game = Game()
    assert game.score == 0
    
    # Manually set score to test property
    game._score = 50
    assert game.score == 50


def test_snake_movement():
    """Test that the snake moves correctly in different directions."""
    # Create a snake at the center of the grid
    initial_position = [(10, 7)]
    snake = Snake(initial_position)
    
    # Test moving right (default direction)
    snake.move()
    assert snake.head == (11, 7)
    assert snake.body == [(11, 7)]
    
    # Change direction to up and move
    snake.change_direction(Direction.UP)
    snake.move()
    assert snake.head == (11, 6)
    assert snake.body == [(11, 6), (11, 7)]
    
    # Change direction to left and move
    snake.change_direction(Direction.LEFT)
    snake.move()
    assert snake.head == (10, 6)
    assert snake.body == [(10, 6), (11, 6), (11, 7)]


def test_snake_growth():
    """Test that the snake grows when instructed."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a new segment without removing the tail
    
    assert len(snake.body) == 2
    assert snake.body == [(6, 5), (5, 5)]
    
    # Grow again
    snake.grow()
    snake.move()  # This should add another segment
    
    assert len(snake.body) == 3
    assert snake.body == [(7, 5), (6, 5), (5, 5)]


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(20, 15)
    
    # Generate new food and check it's within bounds
    new_position = food.generate_food()
    
    assert 0 <= new_position[0] < 20
    assert 0 <= new_position[1] < 15
    assert food.position == new_position


def test_collision_detection_boundary():
    """Test that collisions are detected when the snake hits the boundary."""
    # Create a snake at the edge of the grid
    snake = Snake([(0, 7)])  # Head at left edge
    collision = Collision(20, 15)
    
    # Try to move left - this should cause a boundary collision
    snake.change_direction(Direction.LEFT)
    snake.move()
    
    assert collision.check_collision(snake, Food(20, 15)) is True


def test_collision_detection_self():
    """Test that collisions are detected when the snake hits itself."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (6, 5), (7, 5)])
    snake.change_direction(Direction.UP)
    snake.move()  # This will make the head move to (6, 4)
    snake.change_direction(Direction.LEFT)
    snake.move()  # This will make the head move to (5, 4)
    snake.change_direction(Direction.DOWN)
    snake.move()  # This will make the head move to (5, 5) - same as second segment
    
    collision = Collision(20, 15)
    
    assert collision.check_collision(snake, Food(20, 15)) is True


def test_food_collision():
    """Test that food collision is detected correctly."""
    snake = Snake([(5, 5)])
    food = Food(20, 15)
    food._position = (5, 5)  # Place food at snake head position
    
    collision = Collision(20, 15)
    
    assert collision.check_food_collision(snake, food) is True


def test_no_food_collision():
    """Test that no food collision is detected when snake is not at food position."""
    snake = Snake([(5, 5)])
    food = Food(20, 15)
    food._position = (10, 10)  # Place food elsewhere
    
    collision = Collision(20, 15)
    
    assert collision.check_food_collision(snake, food) is False


def test_game_state_update():
    """Test that the game state updates correctly including score and food generation."""
    game = Game()
    
    # Move snake to eat food
    game._snake._body = [(10, 7)]
    game._food._position = (10, 7)
    
    # Mock the collision checker to avoid actual collision
    with patch.object(game._collision, 'check_collision', return_value=False):
        # Mock the food generation to return a known position
        with patch.object(game._food, 'generate_food', return_value=(15, 15)):
            game._update_game_state()
            
            # Verify snake grew
            assert len(game._snake.body) == 2
            
            # Verify score increased
            assert game._score == 10
            
            # Verify food was regenerated
            assert game._food.position == (15, 15)
            
            # Verify game is not over
            assert not game._game_over


def test_game_over_condition():
    """Test that game over is properly set when collision occurs."""
    game = Game()
    
    # Set up a collision scenario
    game._snake._body = [(5, 5), (6, 5), (7, 5)]
    game._snake.change_direction(Direction.UP)
    game._snake.move()
    game._snake.change_direction(Direction.LEFT)
    game._snake.move()
    game._snake.change_direction(Direction.DOWN)
    game._snake.move()  # This will cause self-collision
    
    # Mock collision to return True
    with patch.object(game._collision, 'check_collision', return_value=True):
        game._update_game_state()
        
        # Verify game is over
        assert game._game_over is True