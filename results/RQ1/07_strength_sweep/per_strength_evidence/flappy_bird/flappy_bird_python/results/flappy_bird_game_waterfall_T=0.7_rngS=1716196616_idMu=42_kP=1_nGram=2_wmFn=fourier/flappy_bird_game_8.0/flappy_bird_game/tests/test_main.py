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
    """Test pipe creation and horizontal movement."""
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
    
    # Check pipe regions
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
    
    # Create a game to get bird instance
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test boundary collision - bird hitting bottom
    bird = game.bird
    bird.y = 600  # Bird touches bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - bird hitting top
    bird.y = -10  # Bird above top
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Test pipe collision - bird hitting pipe upper region
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    bird.x = 175
    bird.y = 190  # Bird is in upper pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test pipe collision - bird hitting pipe lower region
    bird.y = 360  # Bird is in lower pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test pipe collision - bird passing through pipe gap
    bird.y = 275  # Bird is in gap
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
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    assert pipe.scored is False
    
    # Move the bird past the pipe (but before it scores)
    bird = game.bird
    bird.x = 175
    bird.y = 275  # Inside gap, before pipe passes
    game.step()  # Bird moves to x = 100
    assert pipe.scored is False
    
    # Now move bird such that it would score (past trailing edge of pipe)
    # But need to adjust pipe position first
    pipe.x = 100
    bird.x = 150  # Bird is about to pass trailing edge
    game.step()   # Bird moves to x = 100
    # Check scoring condition: passed trailing edge (150) and not yet scored
    # So it should now be scored
    assert pipe.scored is True
    assert game.score == 1


def test_game_over_logic():
    """Test that game transitions to game_over correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Make bird collide with bottom boundary
    bird = game.bird
    bird.y = 600  # Set to bottom boundary
    game.step()   # Apply gravity
    
    # Check if game is over due to boundary collision
    assert game.state == "game_over"
    assert bird.collided is True
    
    # Reset game and check state resets
    game.reset()
    assert game.state == "running"
    assert bird.collided is False
    assert bird.y == 300
    assert bird.vy == 0
    assert game.score == 0
    assert game.pipes == []


def test_reset_functionality():
    """Test that game reset restores initial conditions deterministically."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Modify game state
    game.bird.y = 200
    game.bird.vy = 10
    game.bird.alive = False
    game.score = 10
    
    # Add a pipe
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.pipes[0].scored = True
    
    # Reset game
    game.reset()
    
    # Check everything is reset
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0


def test_complete_game_scenario():
    """Test a complete scenario with multiple pipes and collisions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes
    game.add_pipe(x=200, width=50, gap_y=150, gap_size=150)
    game.add_pipe(x=400, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=600, width=50, gap_y=250, gap_size=150)
    
    # Run steps until game ends due to boundary collision
    steps = 0
    while game.state == "running" and steps < 100:
        if steps % 2 == 0:
            game.flap()
        game.step()
        steps += 1
        
    # Should be game over because of boundary collision
    assert game.state == "game_over"
    assert game.bird.collided is True