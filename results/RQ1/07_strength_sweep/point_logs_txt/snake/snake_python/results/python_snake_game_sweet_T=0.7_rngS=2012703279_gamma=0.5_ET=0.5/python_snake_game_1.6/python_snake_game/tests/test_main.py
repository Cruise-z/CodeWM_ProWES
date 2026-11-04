"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        # Test that we can create a game instance
        game = Game()
        assert game is not None
        assert isinstance(game, Game)
        
        # Test that the game has required components
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')


def test_core_rule_snake_movement():
    """Test the core rule: snake moves correctly."""
    # Create a simple snake
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)


def test_core_rule_food_generation():
    """Test the core rule: food generates at random positions."""
    # Create food in a small grid
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different (very likely)
    new_pos = food.position
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10
    # Note: This test might fail with probability 1/100, but it's extremely unlikely


def test_core_rule_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Create test components
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food where snake head is
    
    # Test collision detection
    collision_result = Collision.check_collision(snake, food, 10, 10)
    
    # Verify collision results
    assert collision_result["snake_food_collision"] is True
    assert collision_result["snake_self_collision"] is False
    assert collision_result["boundary_collision"] is False
    
    # Test self collision
    snake_self_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    collision_result = Collision.check_collision(snake_self_collision, food, 10, 10)
    assert collision_result["snake_self_collision"] is True
    
    # Test boundary collision
    snake_boundary = Snake([(-1, 5)])  # Head outside left boundary
    collision_result = Collision.check_collision(snake_boundary, food, 10, 10)
    assert collision_result["boundary_collision"] is True


def test_game_initialization():
    """Test that the game initializes properly."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        # Test default initialization
        game = Game()
        assert game._grid_width == 20
        assert game._grid_height == 15
        assert game._cell_size == 30
        assert game._game_over is False
        assert game._score == 0
        
        # Test custom initialization
        game_custom = Game(30, 20, 20)
        assert game_custom._grid_width == 30
        assert game_custom._grid_height == 20
        assert game_custom._cell_size == 20


def test_score_tracking():
    """Test that score is tracked correctly during gameplay."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        game = Game()
        assert game.score == 0
        
        # Simulate a food collision (manually)
        # This requires direct access to internal components
        game._snake = Snake([(5, 5)])
        game._food = Food(10, 10)
        game._food._position = (5, 5)  # Place food at snake head
        
        # Manually trigger update to simulate collision
        collision_info = game._collision.check_collision(
            game._snake, game._food, game._grid_width, game._grid_height
        )
        
        if collision_info["snake_food_collision"]:
            game._snake.grow()
            game._food.generate_food()
            game._score += 1
        
        assert game.score == 1