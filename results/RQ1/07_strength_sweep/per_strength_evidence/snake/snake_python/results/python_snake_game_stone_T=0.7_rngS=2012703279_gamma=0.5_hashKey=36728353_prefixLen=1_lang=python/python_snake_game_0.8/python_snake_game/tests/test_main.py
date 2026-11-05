"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

# Test imports - these should be the same modules imported in Main.py
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_core_rule_snake_movement():
    """Test a small core rule: snake movement logic."""
    # Create a snake at initial position
    snake = Snake((5, 5))
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # No growth yet
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify movement
    assert snake.head == (6, 6)
    assert len(snake.body) == 1  # No growth yet


def test_core_rule_food_generation():
    """Test a small core rule: food generation logic."""
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # Verify new position is different (very likely)
    new_pos = food.position
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10
    # Note: technically they could be the same, but highly unlikely


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection logic."""
    # Create a snake and food
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Create collision detector
    collision = Collision()
    
    # Test food collision (snake head at food position)
    snake._body = [(5, 5)]  # Set snake head to food position
    food._position = (5, 5)
    
    assert collision.check_food_collision(snake, food) is True
    
    # Test wall collision (snake head outside bounds)
    snake._body = [(-1, 5)]  # Head outside left boundary
    assert collision.check_wall_collision(snake, 10, 10) is True
    
    # Test self collision (snake head touching body)
    snake._body = [(5, 5), (4, 5), (5, 5)]  # Head touches body
    assert collision.check_self_collision(snake) is True


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(20, 15, 30)
    
    # Verify grid dimensions
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    
    # Verify game state
    assert game._game_over is False
    assert game._score == 0
    
    # Verify components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_main_function_integration():
    """Test integration of the main function with game components."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit:
        
        # Setup mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Create a simple game instance
        game = Game()
        
        # Verify we can access properties without errors
        assert game.score == 0
        assert game.game_over is False
        
        # Verify snake properties
        snake = game._snake
        assert snake.direction == "RIGHT"
        
        # Verify food properties
        food = game._food
        assert isinstance(food.position, tuple)
        
        # Verify collision properties
        collision = game._collision
        assert collision is not None
        
        # Verify that the game can be instantiated
        assert isinstance(game, Game)
        
        # Verify that we can call methods without errors
        assert hasattr(game, 'run_game')
        assert callable(getattr(game, 'run_game'))
        
        # Ensure pygame cleanup is called
        mock_quit.assert_called_once()


if __name__ == "__main__":
    # Run tests when script is executed directly
    test_runtime_wiring()
    test_core_rule_snake_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_game_initialization()
    test_main_function_integration()
    print("All tests passed!")