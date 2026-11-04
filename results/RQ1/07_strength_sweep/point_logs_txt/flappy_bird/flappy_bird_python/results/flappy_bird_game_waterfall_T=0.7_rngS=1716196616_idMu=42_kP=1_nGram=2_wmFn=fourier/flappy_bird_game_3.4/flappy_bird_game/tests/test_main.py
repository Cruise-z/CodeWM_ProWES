"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test that Bird flap correctly changes velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap
    bird.flap()
    assert bird.vy == -8.0
    
    # Flap again
    bird.flap()
    assert bird.vy == -8.0  # Should not change velocity on repeated flap


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    # Apply gravity again
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0
    
    # Update again
    bird.update_position()
    assert bird.y == 304.0


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that Bird reset restores initial conditions."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Change state
    bird.y = 500
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200, y=150)
    assert bird.x == 200
    assert bird.y == 150
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    assert pipe.x == 298.0
    
    # Move again
    pipe.move(-2.0)
    assert pipe.x == 296.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rect: (x, y, width, height)
    # x = 300, y = 0, width = 50, height = 200
    assert upper_rect == (300, 0, 50, 200)
    
    # Lower pipe rect: (x, y, width, height)
    # x = 300, y = 350, width = 50, height = 250
    assert lower_rect == (300, 350, 50, 250)


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 10, 10)
    assert rects_intersect(rect1, rect2) is False
    
    # Rectangles sharing edges don't intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 10, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird inside bounds
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Bird is far away
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird is colliding with pipe upper body
    bird.x = 200
    bird.y = 150
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird is colliding with pipe lower body
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird is between pipe gap (no collision)
    bird.y = 275
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic_movement():
    """Test basic movement mechanics in a single step."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['bird']['vy'] == 0
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['state'] == 'running'
    
    # Step game
    game.step()
    
    # Check updated state
    state = game.get_state()
    assert state['bird']['vy'] == 0.5  # Gravity applied
    assert state['bird']['y'] == 300.5  # Position updated by velocity
    assert state['pipes'][0]['x'] == 298.0  # Pipe moved left


def test_game_step_flap_and_gravity():
    """Test flap effect and gravity application."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Flap
    game.flap()
    
    # Step game
    game.step()
    
    # Check updated state
    state = game.get_state()
    assert state['bird']['vy'] == -7.5  # Flap impulse minus gravity
    assert state['bird']['y'] == 292.5  # Position updated by new velocity


def test_game_step_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Make bird hit bottom boundary
    game.bird.y = 600
    
    # Step game
    game.step()
    
    # Check game over state
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_collision_with_pipe():
    """Test game over when bird hits a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 150
    game.bird.y = 200
    
    # Step game
    game.step()
    
    # Check game over state
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass pipe (but before pipe reaches x=100)
    game.bird.x = 150
    game.bird.y = 150
    
    # Step game multiple times to move bird past the pipe
    for _ in range(20):  # More than enough to pass the pipe
        game.step()
    
    # Check scoring occurred
    state = game.get_state()
    assert state['score'] == 1


def test_game_step_completion_no_active_pipes():
    """Test game completion when no active pipes and flag is set."""
    game = Game(400, 600, 0.5, 2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen to make it inactive
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    pipe.move(-1000)  # Move far off-screen
    
    # Step game to make pipe inactive
    game.step()
    
    # Check game completion state
    state = game.get_state()
    assert state['state'] == 'completed'


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Modify game state
    game.bird.y = 500
    game.bird.vy = 5.0
    game.bird.alive = False
    game.score = 10
    
    # Step game to make a collision
    game.bird.y = 600
    game.step()
    
    # Reset game
    game.reset()
    
    # Check restored initial conditions
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games
    game1 = Game(400, 600, 0.5, 2.0)
    game2 = Game(400, 600, 0.5, 2.0)
    
    # Add same pipes to both
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions on both
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # Check that both games have identical states
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1['bird']['y'] == state2['bird']['y']
    assert state1['bird']['vy'] == state2['bird']['vy']
    assert state1['score'] == state2['score']
    assert state1['state'] == state2['state']