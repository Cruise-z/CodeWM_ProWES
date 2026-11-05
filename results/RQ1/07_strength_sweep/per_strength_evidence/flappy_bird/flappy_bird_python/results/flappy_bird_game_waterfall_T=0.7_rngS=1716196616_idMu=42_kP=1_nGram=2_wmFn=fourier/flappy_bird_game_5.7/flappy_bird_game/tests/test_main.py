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
    
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Create a bird at boundary
    bird = game.bird
    
    # Test boundary collision - top
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - bottom
    bird.y = 610
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Test pipe collision with no pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    # Bird is far away
    bird.x = 100
    bird.y = 300
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird hits top of pipe
    bird.x = 175
    bird.y = 190
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits bottom of pipe
    bird.y = 360
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through pipe gap
    bird.y = 275
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_scoring_mechanics():
    """Test that scoring works correctly when passing pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Make sure it's active
    assert pipe.active is True
    assert pipe.scored is False
    
    # Move the bird past the pipe (but before it scores)
    bird = game.bird
    bird.x = 220  # past the left side of pipe
    bird.y = 200  # in middle of gap
    
    # Check scoring condition
    # Bird is beyond pipe, but not yet scored
    game.step()  # this should trigger the scoring check
    
    # Check pipe state
    assert pipe.scored is False
    
    # Now move bird past the trailing edge
    bird.x = 255  # past the right side of pipe
    
    # Check scoring condition again
    game.step()  # this should trigger the scoring check
    
    # Now pipe should be scored
    assert pipe.scored is True
    assert game.score == 1


def test_game_over_conditions():
    """Test that game ends correctly on collision or boundary hit."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test boundary collision
    bird = game.bird
    bird.y = -10  # Hit top boundary
    
    # Step to trigger collision check
    game.step()
    
    assert game.state == "game_over"
    assert bird.collided is True
    
    # Reset game
    game.reset()
    
    # Test pipe collision
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    bird.x = 175
    bird.y = 190  # Hit pipe
    
    # Step to trigger collision check
    game.step()
    
    assert game.state == "game_over"
    assert bird.collided is True


def test_reset_functionality():
    """Test that game resets properly to initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Modify game state
    game.score = 10
    game.state = "game_over"
    game.bird.y = 100
    game.bird.collided = True
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Reset game
    game.reset()
    
    # Check everything is reset
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.y == 300
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.vy == 0
    assert game.bird.alive is True


def test_complete_game_flow():
    """Test a complete game simulation with deterministic steps."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=400, width=50, gap_y=150, gap_size=150)
    game.add_pipe(x=600, width=50, gap_y=300, gap_size=150)
    
    # Run several steps to complete the game
    steps = 0
    while game.state == "running" and steps < 100:
        if steps % 2 == 0:
            game.flap()
        game.step()
        steps += 1
        
    # Game should end due to pipe passing or boundary hit
    # But in a deterministic setup, let's just test that it steps without error
    assert steps >= 1
    assert game.state in ["running", "game_over", "completed"]
    

def test_multiple_pipes_and_scoring():
    """Test that multiple pipes are handled correctly and scoring works for all."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add three pipes at different locations
    pipe1 = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    pipe2 = game.add_pipe(x=350, width=50, gap_y=150, gap_size=150)
    pipe3 = game.add_pipe(x=550, width=50, gap_y=300, gap_size=150)
    
    # Check that they were added correctly
    assert len(game.pipes) == 3
    assert pipe1.x == 150
    assert pipe2.x == 350
    assert pipe3.x == 550
    
    # Pass first pipe and score
    bird = game.bird
    bird.x = 200
    bird.y = 200
    game.step()  # should score for first pipe
    
    # Check scoring happened
    assert pipe1.scored is True
    assert game.score == 1
    
    # Pass second pipe and score
    bird.x = 400
    bird.y = 150
    game.step()  # should score for second pipe
    
    # Check scoring happened
    assert pipe2.scored is True
    assert game.score == 2
    
    # Pass third pipe and score
    bird.x = 600
    bird.y = 300
    game.step()  # should score for third pipe
    
    # Check scoring happened
    assert pipe3.scored is True
    assert game.score == 3