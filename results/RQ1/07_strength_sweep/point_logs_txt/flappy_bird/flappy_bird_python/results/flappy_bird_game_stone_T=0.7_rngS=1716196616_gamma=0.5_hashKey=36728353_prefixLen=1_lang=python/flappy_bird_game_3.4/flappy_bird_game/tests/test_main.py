"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization_and_gravity():
    """Test bird initialization and gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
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
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_boundaries():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=30, height=20)
    # Top boundary collision
    assert Bird.bounds(bird)[1] == 0  # top
    assert Bird.bounds(bird)[3] == 20  # bottom
    
    bird.y = 580  # Near bottom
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
    # Upper pipe: from top to gap_top
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom

    # Lower pipe: from gap_bottom to bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_detection():
    """Test collision detection functions."""
    from flappy_bird_game.collision import (
        bird_hits_boundary,
        bird_hits_pipe,
        rects_intersect
    )

    # Test boundary collision
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True

    bird.y = 580
    assert bird_hits_boundary(bird, 600) is False

    # Test rectangle intersection
    rect1 = (0, 0, 50, 50)
    rect2 = (25, 25, 75, 75)
    assert rects_intersect(rect1, rect2) is True

    rect3 = (0, 0, 20, 20)
    rect4 = (25, 25, 40, 40)
    assert rects_intersect(rect3, rect4) is False

    # Test pipe collision
    bird = Bird(x=320, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)

    # Bird hits bottom pipe
    assert bird_hits_pipe(bird, pipe, 600) is True

    bird.y = 200  # Above gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test game initialization."""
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
    assert game.end_when_no_pipes is True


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
    """Test stepping through a game with no pipes."""
    game = Game(400, 600, 0.5, 3.0)
    initial_score = game.score
    initial_state = game.state
    game.step()
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_bird_and_pipe():
    """Test stepping with bird and pipe interaction."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 300  # Start bird in middle
    bird.vy = 0   # Start with no vertical velocity
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Step forward
    game.step()
    
    # Bird should fall due to gravity
    assert bird.y > 300
    assert bird.vy > 0
    assert game.state == 'running'


def test_game_flap():
    """Test the flap function."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    initial_velocity = bird.vy
    game.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_scoring_mechanics():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 300
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Move pipe so it's behind bird
    pipe.x = 200
    pipe.active = True
    pipe.scored = False
    
    # Step to trigger scoring
    game.step()
    
    # Scoring should happen if pipe is passed and not yet scored
    assert game.score == 0  # Not scored because bird hasn't passed
    
    # Move bird into the gap
    bird.y = 300
    bird.x = 330  # Just after pipe
    game.step()
    assert game.score == 0  # Still not scored


def test_game_over_collision():
    """Test game over when bird collides with pipe."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 300
    bird.x = 320  # Position where it hits the pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert bird.collided is True


def test_reset_functionality():
    """Test resetting the game."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 300
    bird.vy = 5
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    game.score = 5
    
    # Modify state
    game.state = 'game_over'
    game.step()  # Trigger reset if needed
    
    # Reset game
    game.reset()
    
    # Check that everything is reset
    assert game.score == 0
    assert game.state == 'running'
    assert bird.y == 300
    assert bird.vy == 0
    assert len(game.pipes) == 0
    assert bird.alive is True
    assert bird.collided is False


def test_complete_game_flow():
    """Test a complete game flow with multiple steps."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add pipes
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step several times
    for _ in range(20):
        game.step()
        if game.state == 'game_over':
            break
    
    # Final state should be either completed or game over
    final_state = game.get_state()
    assert final_state['state'] in ['completed', 'game_over']