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
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the objects are properly created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify initial state
    assert game.score == 0
    assert not game.game_over
    assert len(snake.segments) == 3
    assert snake.head == (5, 10)


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection between snake and food."""
    # Create test objects
    snake = Snake([(5, 5)])  # Snake at position (5, 5)
    food = Food(10, 10)      # Food at default position
    collision = Collision(10, 10)
    
    # Test that initially no collision occurs
    assert not collision.check_collision(snake, food)
    
    # Move food to snake's position
    food._position = (5, 5)
    
    # Now there should be a collision
    assert collision.check_collision(snake, food)
    
    # Test wall collision
    snake_at_wall = Snake([(0, 5)])  # Snake at left edge
    assert collision.check_wall_collision(snake_at_wall)
    
    # Test self collision (head collides with body)
    snake_self_collide = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head collides with last segment
    assert collision.check_self_collision(snake_self_collide)
    
    # Test game over condition
    assert collision.check_game_over(snake_at_wall)
    assert collision.check_game_over(snake_self_collide)


def test_snake_movement():
    """Test snake movement functionality."""
    snake = Snake([(5, 5)])
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.get_direction() == (1, 0)  # Right
    
    # Move snake
    snake.move((0, 1))  # Down
    assert snake.head == (5, 6)
    
    # Test direction change
    snake.set_direction((1, 0))  # Right
    assert snake.get_direction() == (1, 0)
    
    # Test invalid direction change (180 degree turn)
    result = snake.set_direction((-1, 0))  # Left (opposite)
    assert result == "Cannot turn 180 degrees"
    
    # Test valid direction change
    result = snake.set_direction((0, -1))  # Up
    assert result == "Direction changed successfully"
    assert snake.get_direction() == (0, -1)


def test_food_generation():
    """Test food generation functionality."""
    food = Food(10, 10)
    
    # Test initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Test respawning
    old_position = food.position
    result = food.respawn()
    assert result == "Food generated successfully"
    assert food.position != old_position
    
    # Test reset
    result = food.reset()
    assert result == "Food generated successfully"
    assert food.position != old_position


def test_game_initialization():
    """Test game initialization and basic properties."""
    game = Game(20, 15)
    
    # Test properties
    assert game.score == 0
    assert not game.game_over
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Test that components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_flip, mock_display, mock_init):
    """Test that the game can run without exceptions."""
    # Mock pygame functions to avoid actual rendering
    mock_display.return_value = MagicMock()
    mock_init.return_value = None
    mock_flip.return_value = None
    mock_pygame_quit.return_value = None
    
    # Mock event handling to simulate quick exit
    with patch('pygame.event.get') as mock_events:
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create game and run it
        game = Game()
        result = game.run_game()
        
        # Verify result
        assert result == "Game completed successfully"