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
    assert bird.vy == 0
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
    """Test pipe creation and movement."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Check pipe properties
    assert isinstance(pipe, Pipe)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Check pipe bounds
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350
    
    # Check pipe body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    expected_upper = (300, 0, 350, 200)
    expected_lower = (300, 350, 350, 600)
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower
    
    # Move the pipe
    game.step()
    assert pipe.x == 298  # moved left by pipe_speed (2.0)


def test_collision_detection():
    """Test boundary and pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    # Create game and bird
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    bird = game.bird
    
    # Test boundary collision - bottom
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - top
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Test pipe collision - no pipe yet
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Position bird to collide with pipe (upper part)
    bird.y = 190
    bird.x = 160
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Position bird to pass through pipe gap (should not collide)
    bird.y = 275
    bird.x = 160
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_scoring_mechanics():
    """Test scoring when passing through pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Make sure it's active
    assert pipe.active is True
    assert pipe.scored is False
    
    # Position bird just before pipe (at the trailing edge)
    game.bird.x = 199  # Just before pipe reaches x=200
    game.bird.y = 275  # Inside gap
    
    # Step to trigger scoring check
    game.step()
    
    # Check scoring happened
    assert pipe.scored is True
    assert game.score == 1
    
    # Check pipe becomes inactive
    assert pipe.active is False
    
    # Reset game to check scoring works again
    game.reset()
    
    # Check pipe is active again
    pipe2 = game.pipes[0]
    assert pipe2.active is True
    assert pipe2.scored is False
    
    # Make sure scoring does not happen twice
    game.bird.x = 200
    game.bird.y = 275
    game.step()
    
    # Score should remain 1
    assert game.score == 1


def test_game_over_mechanics():
    """Test game over conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test boundary collision game over
    game.bird.y = 600  # Hit bottom boundary
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True
    
    # Reset game
    game.reset()
    
    # Test pipe collision game over
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.bird.x = 160
    game.bird.y = 190  # Collide with pipe upper part
    
    # Make sure we're in a good state
    assert len(game.pipes) > 0
    assert game.state == "running"
    
    # Step to trigger collision check
    game.step()
    
    # Check game over condition
    assert game.state == "game_over"
    assert game.bird.collided is True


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
    game.bird.x = 200
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.score = 10
    game.state = "game_over"
    game.bird.collided = True
    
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
    """Test that game completes when no pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    game.step()  # Move pipe off-screen
    
    # Check pipe becomes inactive
    assert len(game.pipes) > 0
    assert game.pipes[0].active is False
    
    # Step more times to remove pipe from list
    game.step()
    game.step()
    
    # Check pipe removed
    assert len(game.pipes) == 0
    
    # Check that game completes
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
    
    # Add same pipes
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions
    for i in range(5):
        if i % 2 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        # Check consistency
        bird1 = game1.bird
        bird2 = game2.bird
        
        assert abs(bird1.x - bird2.x) < 0.001
        assert abs(bird1.y - bird2.y) < 0.001
        assert abs(bird1.vy - bird2.vy) < 0.001
        
        # Check pipe positions match
        if len(game1.pipes) > 0 and len(game2.pipes) > 0:
            assert abs(game1.pipes[0].x - game2.pipes[0].x) < 0.001
        
        # Check scores match
        assert game1.score == game2.score
        
        # Check game states match
        assert game1.state == game2.state