"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization_and_physics():
    """Test Bird initialization and gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Test initial state
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test gravity application
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity  # Velocity should increase by gravity
    
    # Test position update
    bird.update_position()
    assert bird.y == 300.0 + gravity  # Y should increase by velocity
    
    # Test bounds calculation
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0
    
    # Test reset
    bird.reset(x=50.0, y=150.0)
    assert bird.x == 50.0
    assert bird.y == 150.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap_impulse():
    """Test Bird flap impulse effect."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Update position after flap
    bird.update_position()
    assert bird.y == 300.0 - 8.0  # Should go up


def test_bird_boundary_collisions():
    """Test Bird boundary collision detection."""
    world_height = 600
    bird = Bird(x=100.0, y=50.0, width=30, height=20)  # Near top boundary
    
    # Test top boundary collision
    assert bird_hits_boundary(bird, world_height) is True
    
    # Move bird inside bounds
    bird.y = 300.0
    assert bird_hits_boundary(bird, world_height) is False
    
    # Test bottom boundary collision
    bird.y = world_height - 20  # Just touching bottom
    assert bird_hits_boundary(bird, world_height) is True


def test_pipe_initialization_and_movement():
    """Test Pipe initialization and movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Test initial state
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Test gap bounds calculation
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325
    
    # Test body regions calculation
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    assert upper_rect == (300.0, 0, 350.0, 175)  # (left, top, right, bottom)
    assert lower_rect == (300.0, 325, 350.0, 600)
    
    # Test movement
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == 300.0 - dx  # Should move left (negative direction)
    
    # Test pipe deactivation when moved off-screen
    pipe.x = -50.0  # Off-screen to the left
    assert pipe.active is False


def test_collision_detection():
    """Test collision detection functions."""
    # Test rectangle intersection
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    rect_c = (0, 0, 5, 5)
    rect_d = (6, 6, 10, 10)
    assert rects_intersect(rect_c, rect_d) is False
    
    # Test bird vs boundary collision
    bird = Bird(x=100.0, y=50.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 300.0
    assert bird_hits_boundary(bird, 600) is False
    
    # Test bird vs pipe collision
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=50, gap_y=250, gap_size=150)
    
    # Bird should collide with pipe body
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.x = 200.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization and basic state."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Test initial state
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Verify pipe was added correctly
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_with_no_pipes():
    """Test stepping through game with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Step a few times
    for _ in range(5):
        game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy > 0.0
    assert game.state == 'running'


def test_game_step_with_pipes():
    """Test stepping through game with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Step until bird passes the pipe
    while game.bird.x < 350:
        game.step()
    
    # Bird should have passed the pipe
    assert game.score == 1
    assert game.pipes[0].scored is True
    
    # Continue stepping to game over
    while game.state == 'running':
        game.step()
    
    # Game should be over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.bird.vy == 0.0
    
    # Perform flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.step()  # Move past pipe
    assert game.score == 1
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test getting game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'score', 'state'}
    assert set(state.keys()) >= expected_keys
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_completion_when_no_pipes():
    """Test game completion when configured and no active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    while game.pipes[0].active:
        game.step()
    
    # Game should complete when no active pipes remain
    assert game.state == 'completed'