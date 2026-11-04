"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization_and_gravity():
    """Test bird initialization and gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False

    # Apply gravity and check velocity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5

    # Update position and check
    bird.update_position()
    assert bird.y == 300.5


def test_bird_flap():
    """Test bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_boundaries():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=30, height=30)
    # Top boundary collision
    assert Bird.bounds(bird)[1] == 0  # top
    assert Bird.bounds(bird)[3] == 30  # bottom
    
    bird.y = 570  # Near bottom boundary
    assert Bird.bounds(bird)[3] == 600  # bottom boundary


def test_pipe_placement_and_movement():
    """Test pipe placement and movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False

    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297


def test_pipe_gap_bounds():
    """Test pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = Pipe.gap_bounds(pipe)
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = Pipe.body_regions(pipe, 600)
    # Upper pipe rect: (x, 0, x+width, gap_y - gap_size/2)
    assert upper_rect == (300, 0, 360, 175)
    # Lower pipe rect: (x, gap_y + gap_size/2, x+width, 600)
    assert lower_rect == (300, 325, 360, 600)


def test_collision_detection():
    """Test collision detection between bird and pipe/boundary."""
    from flappy_bird_game.collision import (
        bird_hits_boundary,
        bird_hits_pipe,
        rects_intersect
    )

    # Test boundary collision
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True

    bird.y = 570
    assert bird_hits_boundary(bird, 600) is False

    # Test pipe collision
    bird = Bird(x=320, y=200, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Bird above gap - no collision
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird below gap - collision
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test rectangle intersection
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    rect3 = (0, 0, 5, 5)
    rect4 = (6, 6, 10, 10)
    assert rects_intersect(rect3, rect4) is False


def test_game_initialization():
    """Test game initialization and state."""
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
    assert game.end_when_no_pipes is False


def test_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_with_no_pipes():
    """Test game step when no pipes are present."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    assert bird.alive is True
    
    # Step forward
    game.step()
    
    # Bird should fall due to gravity
    assert bird.y > 300
    assert game.state == 'running'


def test_game_step_with_collision():
    """Test game step with bird colliding with ground."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    
    # Position bird at ground level
    bird.y = 570  # Just before ground
    bird.vy = 0.5  # Moving down
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step with bird colliding with pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    bird = game.bird
    bird.x = 320  # Inside pipe horizontally
    bird.y = 320  # Inside pipe vertically (below gap)
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert bird.collided is True


def test_scoring_mechanics():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass the pipe
    bird = game.bird
    bird.x = 360  # After the pipe's trailing edge
    
    # Step to trigger scoring
    game.step()
    
    # Verify scoring occurred
    assert game.score == 1
    assert pipe.scored is True


def test_reset_functionality():
    """Test game reset restores initial conditions."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    bird = game.bird
    bird.x = 360
    game.step()  # Trigger scoring
    
    # Reset game
    game.reset()
    
    # Verify reset conditions
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert bird.alive is True
    assert bird.collided is False
    assert bird.x == 100  # Default bird position
    assert bird.y == 300  # Default bird position
    assert bird.vy == 0   # Default bird velocity


def test_get_state():
    """Test get_state returns correct dictionary."""
    game = Game(400, 600, 0.5, 3.0)
    
    state = game.get_state()
    expected_keys = ['score', 'state']
    for key in expected_keys:
        assert key in state
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_end_when_no_pipes():
    """Test game completion when no active pipes and end_when_no_pipes is True."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Step without pipes
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'