"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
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
    
    # Verify that the objects were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake with a known initial position
    initial_position = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.segments == initial_position
    assert snake.head == (5, 10)
    assert snake.get_direction() == (1, 0)  # Moving right
    
    # Move the snake
    result = snake.move()
    
    # Verify movement result
    assert result == "Snake moved successfully"
    
    # Verify new head position (should be one step to the right)
    expected_new_head = (6, 10)
    assert snake.head == expected_new_head
    
    # Verify that the rest of the segments shifted
    expected_segments = [expected_new_head, (5, 10), (4, 10)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with specific grid size
    grid_width = 10
    grid_height = 8
    food = Food(grid_width, grid_height)
    
    # Verify initial food position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < grid_width
    assert 0 <= pos[1] < grid_height
    
    # Generate new food
    result = food.generate_food()
    
    # Verify result
    assert result == "Food generated successfully"
    
    # Verify new food position is within bounds
    new_pos = food.position
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2
    assert 0 <= new_pos[0] < grid_width
    assert 0 <= new_pos[1] < grid_height


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    grid_width = 10
    grid_height = 8
    collision = Collision(grid_width, grid_height)
    
    # Test wall collision - snake at boundary
    snake_at_boundary = Snake([(grid_width - 1, 0)])  # Head at right edge
    assert collision.check_wall_collision(snake_at_boundary) == True
    
    # Test wall collision - snake inside bounds
    snake_inside = Snake([(5, 5)])
    assert collision.check_wall_collision(snake_inside) == False
    
    # Test self collision - snake with head overlapping body
    snake_self_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head overlaps body
    assert collision.check_self_collision(snake_self_collision) == True
    
    # Test self collision - snake without self collision
    snake_no_self_collision = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(snake_no_self_collision) == False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that all components are properly initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Check initial values
    assert game._game_over == False
    assert game._score == 0
    
    # Check that components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_state_access():
    """Test accessing the game state."""
    game = Game()
    
    # Get initial game state
    state = game.get_game_state()
    
    # Verify state structure
    assert isinstance(state, dict)
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    assert "score" in state
    
    # Verify initial values
    assert state["game_over"] == False
    assert state["score"] == 0
    
    # Verify that snake segments match initial position
    expected_segments = [(5, 10), (4, 10), (3, 10)]
    assert state["snake_segments"] == expected_segments
    
    # Verify food position is valid
    food_pos = state["food_position"]
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    assert 0 <= food_pos[0] < game._grid_width
    assert 0 <= food_pos[1] < game._grid_height


def test_direction_change():
    """Test changing the snake's direction."""
    snake = Snake()
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    assert result == "Direction changed successfully"
    assert snake.get_direction() == (0, -1)
    
    # Try invalid direction change (180 degree turn)
    result = snake.change_direction((0, 1))  # Opposite direction
    assert result == "Invalid direction change (cannot turn 180 degrees)"
    # Direction should remain unchanged
    assert snake.get_direction() == (0, -1)
    
    # Valid direction change
    result = snake.change_direction((1, 0))
    assert result == "Direction changed successfully"
    assert snake.get_direction() == (1, 0)


def test_score_tracking():
    """Test score tracking functionality."""
    game = Game()
    
    # Initial score
    assert game.get_score() == 0
    
    # Change score directly
    game._score = 50
    assert game.get_score() == 50
    
    # Test score reset after game restart (simulated)
    game._score = 0
    assert game.get_score() == 0


def test_game_run_simulation():
    """Test the game run simulation."""
    # Mock the update_game_state method to avoid actual pygame dependency
    with patch.object(Game, '_update_game_state'):
        game = Game()
        
        # Run the game (this simulates a single tick)
        result = game.run_game()
        
        # Should return success message
        assert result == "Game completed successfully"
        
        # Game should not be over initially
        assert game._game_over == False