"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Second flap should apply another impulse
    bird.flap()
    assert bird.vy == -16.0  # -8.0 + (-8.0)


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial position
    assert bird.x == 100.0
    assert bird.y == 300.0
    
    # Update with velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == 305.0  # 300.0 + 5.0
    
    # Update again
    bird.update_position()
    assert bird.y == 310.0  # 305.0 + 5.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe left by 3 units
    pipe.move(-3.0)
    assert pipe.x == 297.0
    
    # Move again
    pipe.move(-3.0)
    assert pipe.x == 294.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200.0
    assert gap_bottom == 350.0  # 200 + 150


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-overlapping rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Overlapping rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching edges (should not intersect)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Inside boundaries - should not collide
    assert bird_hits_boundary(bird, 600) is False
    
    # Hit top boundary
    bird.y = 0.0
    assert bird_hits_boundary(bird, 600) is True
    
    # Hit bottom boundary
    bird.y = 570.0  # 600 - 30 (bird height)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    
    # Bird above pipe gap - should not collide
    bird.y = 150.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird below pipe gap - should not collide
    bird.y = 370.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird inside pipe gap - should collide
    bird.y = 250.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird touching top of pipe - should collide
    bird.y = 200.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird touching bottom of pipe - should collide
    bird.y = 350.0
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization with standard parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping through game without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300.0


def test_game_step_with_pipes():
    """Test stepping through game with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0
    
    # Pipe should have moved
    assert game.pipes[0].x < 300.0


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe at x=300
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 330.0  # After the pipe's right edge
    
    # Step to trigger scoring
    game.step()
    
    # Score should be 1
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game over condition when bird collides."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120.0
    game.bird.y = 250.0  # Inside the gap
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 330.0
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be back to initial state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = ['score', 'state', 'bird_x', 'bird_y', 'bird_velocity', 'pipes']
    for key in expected_keys:
        assert key in state
    
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird_x'] == 100.0
    assert state['bird_y'] == 300.0
    assert state['bird_velocity'] == 0.0
    assert state['pipes'] == []


def test_game_completion_when_no_active_pipes():
    """Test game completion when end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Set end condition
    game.end_when_no_pipes = True
    
    # Initially no pipes, so should complete immediately
    game.step()
    assert game.state == 'completed'
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Step until pipe goes off screen
    while game.pipes[0].x > -game.pipes[0].width:
        game.step()
    
    # Game should now be completed
    assert game.state == 'completed'