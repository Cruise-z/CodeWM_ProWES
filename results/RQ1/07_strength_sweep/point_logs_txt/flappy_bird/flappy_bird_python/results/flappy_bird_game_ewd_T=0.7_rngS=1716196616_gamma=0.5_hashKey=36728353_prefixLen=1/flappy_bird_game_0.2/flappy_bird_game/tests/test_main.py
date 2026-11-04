"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics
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


def test_bird_initialization_and_physics():
    """Test Bird initialization and basic physics behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Test initial state
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test flap impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Test gravity application
    bird.apply_gravity(0.5)
    assert bird.vy == -7.5  # -8.0 + 0.5
    
    # Test position update
    bird.update_position()
    assert bird.y == 292.5  # 300.0 + (-7.5)
    
    # Test bounds calculation
    left, top, right, bottom = bird.bounds()
    assert left == 85.0  # 100.0 - 30/2
    assert top == 290.0  # 300.0 - 20/2
    assert right == 115.0  # 100.0 + 30/2
    assert bottom == 310.0  # 300.0 + 20/2
    
    # Test reset
    bird.reset(50.0, 150.0)
    assert bird.x == 50.0
    assert bird.y == 150.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization_and_movement():
    """Test Pipe initialization and movement behavior."""
    pipe = Pipe(x=200.0, width=50, gap_y=200, gap_size=150)
    
    # Test initial state
    assert pipe.x == 200.0
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Test movement
    pipe.move(-2.0)
    assert pipe.x == 198.0  # 200.0 - 2.0
    
    # Test gap bounds calculation
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 50.0  # 200 - 150/2
    assert gap_bottom == 350.0  # 200 + 150/2
    
    # Test body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    assert upper_rect == (175.0, 0.0, 225.0, 50.0)  # (x - width/2, 0, x + width/2, gap_top)
    assert lower_rect == (175.0, 350.0, 225.0, 600.0)  # (x - width/2, gap_bottom, x + width/2, world_height)


def test_collision_detection():
    """Test collision detection functions."""
    # Test boundary collision
    bird = Bird(x=100.0, y=5.0, width=30, height=20)  # Near top boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 595.0  # Near bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 300.0  # Middle - no collision
    assert bird_hits_boundary(bird, 600) is False
    
    # Test pipe collision - bird above gap
    pipe = Pipe(x=100.0, width=50, gap_y=300, gap_size=100)
    bird = Bird(x=100.0, y=200.0, width=30, height=20)  # Above gap
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Test pipe collision - bird below gap
    bird.y = 400.0  # Below gap
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Test pipe collision - bird collides with upper pipe
    bird.y = 290.0  # Colliding with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test pipe collision - bird collides with lower pipe
    bird.y = 310.0  # Colliding with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test rectangle intersection
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    rect3 = (0, 0, 5, 5)
    rect4 = (6, 6, 10, 10)
    assert rects_intersect(rect3, rect4) is False


def test_game_initialization():
    """Test Game initialization and basic setup."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test initial state
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    
    # Test bird initialization
    assert isinstance(game.bird, Bird)
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.width == 30
    assert game.bird.height == 20
    
    # Test empty pipes list
    assert game.pipes == []


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Verify pipe was added correctly
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_game_step_without_collision():
    """Test game stepping without collisions."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # Check bird moved due to gravity
    assert game.bird.y > 300.0  # Should have fallen
    
    # Check pipe moved
    assert game.pipes[0].x < 200.0  # Should have moved left
    
    # Game should still be running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_flap():
    """Test bird flapping behavior."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # Default flap_impulse
    
    # Step to see effect
    game.step()
    
    # Position should change
    assert game.bird.y < 300.0  # Should have moved up


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 125  # Past the pipe's x position
    
    # Step until pipe is scored
    while not game.pipes[0].scored:
        game.step()
    
    # Score should increment
    assert game.score == 1
    
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True
    
    # Game should still be running
    assert game.state == 'running'


def test_game_collision_with_boundaries():
    """Test game over when bird hits boundaries."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Move bird to top boundary
    game.bird.y = 5.0
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipes():
    """Test game over when bird hits pipes."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 290  # Collide with upper pipe
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Make some changes
    game.bird.x = 200.0
    game.bird.y = 400.0
    game.score = 5
    game.state = 'game_over'
    
    # Reset
    game.reset()
    
    # Check everything is reset
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert game.pipes == []
    assert len(game.pipes) == 0


def test_game_completion_when_no_pipes():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe and move it off screen
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.pipes[0].move(-400)  # Move pipe off screen
    
    # Step to trigger completion check
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'
    assert game.bird.alive is True


def test_game_deterministic_behavior():
    """Test that game behavior is deterministic across runs."""
    # Create two identical games
    game1 = Game(400, 600, 0.5, 2.0)
    game2 = Game(400, 600, 0.5, 2.0)
    
    # Add same pipes to both
    game1.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Take same actions
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # Results should be identical
    assert game1.bird.x == game2.bird.x
    assert game1.bird.y == game2.bird.y
    assert game1.bird.vy == game2.bird.vy
    assert game1.score == game2.score
    assert game1.state == game2.state