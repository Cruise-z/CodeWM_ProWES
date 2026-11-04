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

    # Apply gravity and update position
    bird.apply_gravity(0.5)
    bird.update_position()
    assert bird.vy == 0.5
    assert bird.y == 300.5

    # Apply gravity again
    bird.apply_gravity(0.5)
    bird.update_position()
    assert bird.vy == 1.0
    assert bird.y == 301.5


def test_bird_flap():
    """Test bird flap impulse effect."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - 8.0  # Default flap_impulse is 8.0


def test_bird_boundaries():
    """Test bird boundary collisions."""
    bird = Bird(x=100, y=0, width=30, height=30)  # At top boundary
    assert bird.bounds() == (100, 0, 130, 30)

    bird.y = 570  # Near bottom boundary
    assert bird.bounds() == (100, 570, 130, 600)

    bird.y = 600  # At bottom boundary
    assert bird.bounds() == (100, 600, 130, 630)


def test_pipe_placement_and_movement():
    """Test pipe placement and movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False

    # Test movement
    pipe.move(-3.0)
    assert pipe.x == 297

    # Test gap bounds
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325

    # Test body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    assert upper_rect == (300, 0, 360, 175)  # (left, top, right, bottom)
    assert lower_rect == (300, 325, 360, 600)


def test_collision_detection():
    """Test collision detection logic."""
    # Import collision module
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

    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True

    # Test pipe collision - no collision
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False

    # Test pipe collision - collision with upper pipe
    bird = Bird(x=320, y=100, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Test pipe collision - collision with lower pipe
    bird = Bird(x=320, y=500, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Test rectangle intersection
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True

    rect3 = (0, 0, 5, 5)
    rect4 = (10, 10, 15, 15)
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
    assert game.end_when_no_pipes is False
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert isinstance(pipe, Pipe)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game stepping without collisions."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)

    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['state'] == 'running'

    # Step the game
    game.step()

    # After one step, bird should have moved down due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    assert game.pipes[0].x < 300  # Pipe moved left
    assert game.score == 0  # No pipe passed yet
    assert game.state == 'running'


def test_game_flap():
    """Test the flap action in the game."""
    game = Game(400, 600, 0.5, 3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - 8.0  # Default flap_impulse is 8.0


def test_scoring_mechanics():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird at the trailing edge of the pipe
    game.bird.x = 360  # Just after pipe's right edge
    game.bird.y = 300  # Center of gap
    
    # Step to trigger scoring
    game.step()
    
    # Verify scoring occurred
    assert game.score == 1
    assert pipe.scored is True

    # Step again - should not score again
    game.step()
    assert game.score == 1  # Still one point
    assert pipe.scored is True


def test_game_over_collision():
    """Test game over condition when bird collides."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird at a collision point
    game.bird.x = 320
    game.bird.y = 100  # Upper pipe collision point
    
    # Step to trigger collision
    game.step()
    
    # Verify game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_reset_functionality():
    """Test resetting the game to initial state."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.flap()
    game.step()
    
    # Modify state
    original_score = game.score
    original_bird_x = game.bird.x
    original_bird_y = game.bird.y
    
    # Reset game
    game.reset()
    
    # Verify reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100  # Default bird starting x
    assert game.bird.y == 300  # Default bird starting y
    assert game.bird.vy == 0  # Default bird velocity
    assert len(game.pipes) == 0  # All pipes cleared


def test_end_when_no_pipes():
    """Test game completion when configured and no active pipes."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True  # Enable this feature
    
    # Add a pipe and pass it
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360  # Position past pipe
    game.step()
    
    # Now remove all pipes
    game.pipes.clear()
    
    # Step to trigger completion check
    game.step()
    
    # Verify completion
    assert game.state == 'completed'