"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_initialization():
    """Test that the game initializes correctly with default parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_bird_physics():
    """Test bird physics including gravity and flapping."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Check initial bird state
    bird = game.bird
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False
    
    # Apply gravity
    game.step()
    assert bird.vy == 0.5  # gravity should increase velocity
    assert bird.y == 300.5  # new position should reflect velocity
    
    # Flap
    game.flap()
    assert bird.vy == -8.0  # flap should give upward impulse
    assert bird.y == 300.5  # position doesn't change immediately
    
    # Step after flap
    game.step()
    assert bird.y == 292.5  # should now move upward


def test_pipe_placement_and_movement():
    """Test pipe creation and horizontal movement."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert isinstance(pipe, Pipe)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Check pipe regions
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350
    
    # Check body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom (gap top)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top (gap bottom)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom
    
    # Move the pipe
    game.step()
    assert pipe.x == 298  # moved left by pipe_speed (2.0)


def test_collision_detection():
    """Test boundary and pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test boundary collision - bird hitting bottom
    bird = game.bird
    bird.y = 600  # Just at the bottom edge
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - bird hitting top
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - bird within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Create a pipe and test collision with it
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    # Bird hits top of pipe (upper region)
    bird.y = 190
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits bottom of pipe (lower region)
    bird.y = 360
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through pipe gap (no collision)
    bird.y = 275
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_scoring_mechanics():
    """Test that scoring occurs exactly once when passing a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Make sure we're at the start
    assert game.score == 0
    assert pipe.scored is False
    
    # Move the bird past the pipe (but before it passes completely)
    bird = game.bird
    bird.x = 160  # Just before pipe center
    bird.y = 275  # Inside gap
    
    # Step to trigger scoring check
    game.step()
    
    # Score should not change yet because the bird hasn't passed the trailing edge
    assert game.score == 0
    assert pipe.scored is False
    
    # Now move bird past the trailing edge
    bird.x = 200  # After the trailing edge
    game.step()
    
    # Score should increment and pipe marked as scored
    assert game.score == 1
    assert pipe.scored is True
    
    # Trying to score again should not change score
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_over_mechanics():
    """Test that game ends correctly upon collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and position bird to collide
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    bird = game.bird
    
    # Position bird to hit pipe
    bird.y = 200
    bird.x = 175
    bird.vy = 0
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert bird.collided is True
    assert bird.alive is False


def test_reset_functionality():
    """Test that game resets properly to initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Modify game state
    game.bird.y = 100
    game.bird.vy = 10
    game.bird.alive = False
    game.bird.collided = True
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.score = 10
    game.state = "game_over"
    
    # Reset game
    game.reset()
    
    # Check everything is reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_completion_condition():
    """Test that game completes when no active pipes and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and move it off-screen to make it inactive
    pipe = game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    # Make sure it's active
    assert pipe.active is True
    
    # Move game forward enough to remove pipe from active list
    for _ in range(200):  # More than enough to remove pipe
        game.step()
        
    # Check pipe is inactive
    assert pipe.active is False
    
    # With end_when_no_pipes=True, game should complete
    assert game.state == "completed"
    

def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games and run same sequence of actions
    game1 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    game2 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add same pipes to both
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Perform same sequence of actions
    for i in range(5):
        if i % 2 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        # Check that both games are in same state
        assert game1.bird.y == game2.bird.y
        assert game1.bird.vy == game2.bird.vy
        assert game1.score == game2.score
        assert len(game1.pipes) == len(game2.pipes)